
/************************************************}
{                                                }
{   JDK 1.1                                      }
{   Extensions graphiques compatibles QuickDraw  }
{   P.Chassignet, Ecole Polytechnique, 1998      }
{                                                }
{   dernie`re mise a` jour: 24/11/98             }
{                                                }
{************************************************/

import java.awt.*;
import java.awt.ActiveEvent;

/**
 * This class implements QuickDraw-like drawing routines onto a DrawingFrame.
 * @version  24 nov 1998
 * @author   Philippe Chassignet, Ecole Polytechnique
 * @see      DrawingFrame
 */
public final class GrafPort {

  /**
   * Used to specify the normal paint mode.
   * @see      #penMode(int)
   */
  public static final int PAT_COPY =  8;

  /**
   * Used to specify the XOR paint mode.
   * @see      #penMode(int)
   */
  public static final int PAT_XOR  = 10;

  /**
   * Used to specify the black paint color.
   * @see      #foreColor(int)
   */
  public static final int BLACK_COLOR = 33;

  /**
   * Used to specify the white paint color.
   * @see      #foreColor(int)
   */
  public static final int WHITE_COLOR = 30;

  /**
   * Used to specify the red paint color.
   * @see      #foreColor(int)
   */
  public static final int RED_COLOR = 205;

  /**
   * Used to specify the green paint color.
   * @see      #foreColor(int)
   */
  public static final int GREEN_COLOR = 341;

  /**
   * Used to specify the blue paint color.
   * @see      #foreColor(int)
   */
  public static final int BLUE_COLOR = 409;

  /**
   * Used to specify the cyan paint color.
   * @see      #foreColor(int)
   */
  public static final int CYAN_COLOR = 273;

  /**
   * Used to specify the magenta paint color.
   * @see      #foreColor(int)
   */
  public static final int MAGENTA_COLOR = 137;

  /**
   * Used to specify the yellow paint color.
   * @see      #foreColor(int)
   */
  public static final int YELLOW_COLOR = 69;

  /**
   * Used to specify no modifier in the button state .
   * @see      #buttonState()
   */
  public static final int NONE = DrawingFrame.NONE;

  /**
   * Used to encode the shift modifier in the button state.
   * @see      #buttonState()
   */
  public static final int SHIFT = DrawingFrame.SHIFT;

  /**
   * Used to encode the control modifier in the button state.
   * @see      #buttonState()
   */
  public static final int CONTROL = DrawingFrame.CONTROL;

  /**
   * Used to encode the meta modifier in the button state.
   * @see      #buttonState()
   */
  public static final int META = DrawingFrame.META;

  /* working stuff */
  private int x_points[];
  private int y_points[];
  private Rect ovalRect;

  /* interface with the DrawingFrame */
  private DrawingFrame drawing;
  private Graphics grafPort;

  /* local graphic context */
  private int current_x, current_y;
  private int paint_mode;
  private int pen_w, pen_h;
  private Color fore_color;
  private Color back_color;
  private Font font;
  private FontMetrics metrics;

// Init

  /**
   * Constructs and initializes a GrafPort with the specified title.
   * Initializes the attached DrawingFrame and others ressources.
   */
  public GrafPort(String title) {
    x_points = new int[6];
    y_points = new int[6];
    ovalRect = new Rect();
    drawing = new DrawingFrame(title);
    grafPort = drawing.getGraf();
//    font = new Font("Dialog", Font.PLAIN, 12);
    font = new Font("Serif", Font.PLAIN, 12);
    grafPort.setFont(font);
    metrics = grafPort.getFontMetrics();
    setDrawingRect(new Rect(400, 40, 600, 240));
    reset();
  }

  /**
   * Constructs and initializes a GrafPort named "Drawing".
   */
  public GrafPort() {
    this("Drawing");
  }

  /**
   * Resets the attached DrawingFrame and drawing context.
   */
  public void reset() {
    drawing.reset();
    current_x = 0; current_y = 0;
    paint_mode = PAT_COPY;
    pen_w = 1; pen_h = 1;
//    penPat(black);
    fore_color = Color.black;
    back_color = Color.white;
  }
  
  /**
   * Disposes of this GrafPort and attached objects.
   */
  public synchronized void dispose() {
    metrics = null;
    grafPort.dispose();
    grafPort = null;
    drawing.dispose();
    drawing = null;
  }

  /**
   * Called by the garbage collector when there are no more reference to 
   * this GrafPort.
   */
  public void finalize() {
    dispose();
  }

// private expose

  private void exposeLine(int x1, int y1, int x2, int y2) {
    int min_x, max_x, min_y, max_y;

    if ( x1 < x2 )
      { min_x = x1; max_x = x2; }
    else
      { min_x = x2; max_x = x1; }
    if ( y1 < y2 )
      { min_y = y1; max_y = y2; }
    else
      { min_y = y2; max_y = y1; }
    drawing.doExpose(min_x, min_y, max_x+1, max_y+1);
  }

  private void exposePoints(int x[], int y[], int count) {
    int min_x, max_x, min_y, max_y;
    int i;

    min_x = min_y =  32767;
    max_x = max_y = -32768;
    for( i = 0; i < count; i++ ) {
      if ( x[i] < min_x )
        min_x = x[i];
      if ( x[i] > max_x )
        max_x = x[i];
      if ( y[i] < min_y )
        min_y = y[i];
      if ( y[i] > max_y )
        max_y = y[i];
    }
    drawing.doExpose(min_x, min_y, max_x, max_y);
  }

  private void exposeRect(Rect r) {
    drawing.doExpose(r.left, r.top, r.right, r.bottom);
  }

// private drawing context

  private void setPaintMode(int mode, Color color) {
    if ( mode == PAT_XOR ) {
      grafPort.setColor(Color.black);
      grafPort.setXORMode(Color.white);
/*
    if ( mode == PAT_XOR ) {
      grafPort.setColor(fore_color);
      grafPort.setXORMode(back_color);
*/
    } else {
      grafPort.setPaintMode();
      grafPort.setColor(color);
    }
  }

  private static Color switchColor(int color) {
    switch(color) {
      case BLACK_COLOR:
        return Color.black;
      case WHITE_COLOR:
        return Color.white;
      case RED_COLOR:
        return Color.red;
      case GREEN_COLOR:
        return Color.green;
      case BLUE_COLOR:
        return Color.blue;
      case CYAN_COLOR:
        return Color.cyan;
      case MAGENTA_COLOR:
        return Color.magenta;
      case YELLOW_COLOR:
        return Color.yellow;
      default:
        return null;
    }
  }

// private drawing lines

  private void thickLine(int x, int y) {
    int xD, yD;

    xD = current_x;
    yD = current_y;
    if ( ((x >= 0) && (y >= 0)) || ((x < 0) && (y < 0)) )
      xD += pen_w;
    x_points[0] = xD;
    y_points[0] = yD;
    xD += x;
    yD += y;
    x_points[1] = xD;
    y_points[1] = yD;
    if ( y >= 0 )
      yD += pen_h;
    else if ( x >= 0 )
      xD += pen_w;
    else
      xD -= pen_w;
    x_points[2] = xD;
    y_points[2] = yD;
    if ( y < 0 )
      yD += pen_h;
    else if ( x >= 0 )
      xD -= pen_w;
    else
      xD += pen_w;
    x_points[3] = xD;
    y_points[3] = yD;
    xD -= x;
    yD -= y;
    x_points[4] = xD;
    y_points[4] = yD;
    if ( y >= 0 )
      yD -= pen_h;
    else if ( x >= 0 )
      xD -= pen_w;
    else
      xD += pen_w;
    x_points[5] = xD;
    y_points[5] = yD;
    grafPort.fillPolygon(x_points, y_points, 6);
    exposePoints(x_points, y_points, 6);
  }

  private void thinLine(int x, int y) {
    grafPort.drawLine(current_x, current_y, current_x+x, current_y+y);
    exposeLine(current_x, current_y, current_x+x, current_y+y);
  }

// private flood shapes

  private void floodRect(Rect r) {
    grafPort.fillRect(r.left, r.top, r.right - r.left, r.bottom - r.top);
    exposeRect(r);
  }

  private void floodOval(Rect r) {
    grafPort.fillArc(r.left, r.top, 
                     r.right - r.left - 1, r.bottom - r.top - 1,
                     0, 360);
    exposeRect(r);
  }

  private void floodRoundRect(Rect r, int arcWidth, int arcHeight) {
    grafPort.fillRoundRect(r.left, r.top, r.right - r.left, r.bottom - r.top, 
                           arcWidth, arcHeight);
    exposeRect(r);
  }

  private void floodArc(Rect r, int startAngle, int arcAngle) {
    grafPort.fillArc(r.left, r.top, 
                     r.right - r.left - 1, r.bottom - r.top - 1, 
                     90-startAngle, -arcAngle);
    exposeRect(r);
  }

  private void floodPoly(Point[] points, int pCount) {
    int xPoints[] = new int[pCount];
    int yPoints[] = new int[pCount];

    for (int i = 0; i < pCount; i++ ) {
      xPoints[i] = points[i].h;
      yPoints[i] = points[i].v;
    }
    grafPort.fillPolygon(xPoints, yPoints, pCount);
    exposePoints(xPoints, yPoints, pCount);
  }

// Windows

  /**
   * Sets the drawing bounds of the attached DrawingFrame as specified by the 
   * given Rect object.
   * @param       r  a Rect object that specifies the new screen coordinates.
   * @see         Rect
   */
  public void setDrawingRect(Rect r) {
    drawing.setPortBounds(r.getRectangle());
  }

  /**
   * Gets the drawing bounds of the attached DrawingFrame.
   * @return      r  a Rect object filled with the screen coordinates.
   * @see         Rect
   */
  public Rect getDrawingRect() {
    return new Rect().setRect(drawing.getPortBounds());
  }

  /**
   * Makes the attached DrawingFrame visible and brings it to the front.
   */
  public void showDrawing() {
    drawing.setVisible(true);
  }

  /**
   * Hides the attached DrawingFrame.
   */
  public void hideDrawing() {
    drawing.setVisible(false);
  }

// Mouse

  /**
   * Returns the state of the mouse button for the attached DrawingFrame.
   * @return      <code>true</code> if the button is currently down after 
   *                being pressed in the DrawingFrame;
   *              <code>false</code> otherwise.
   */
  public boolean button() {
    Thread.yield();
    return drawing.getButton();
  }

  /**
   * Waits until the mouse button is pressed in the attached DrawingFrame.
   */
  public void waitClickDown() {
    do { Thread.yield(); } while (!drawing.waitClick());
  }

  /**
   * Waits until the mouse button is released after being pressed in the 
   * attached DrawingFrame.
   */
  public void waitClickUp() {
    do { Thread.yield(); } while (drawing.waitClick());
  }

  /**
   * Returns the current mouse location (relative to the attached DrawingFrame)
   * as a Point object.
   * @return      the Point object.
   * @see         Point
   */
  public Point getMouse() {
    Thread.yield();
    return new Point().setPt(drawing.getMouse());
  }

  /**
   * Waits until the mouse button is pressed and then released in the 
   * attached DrawingFrame.
   * Returns the mouse location (relative to the DrawingFrame) at the 
   * release time as a Point object.
   * @return      the Point object.
   * @see         Point
   */
  public Point getClick() {
    waitClickDown();
    waitClickUp();
    return new Point().setPt(drawing.getMouse());
  }

  /**
   * Waits until the mouse button is released, after being pressed, or until 
   * the mouse location is dragged.
   * Stores the issued mouse location (relative to the attached DrawingFrame)
   * in the given point.
   * @param       p  the modified Point object.
   * @see         Point
   */
  public boolean trackMouse(Point p) {
    Thread.yield();
    p.setPt(drawing.waitMouse());
    return drawing.getButton();
  }
  
  /**
   * Returns the int value that describes the modifier keys state at the 
   * time of the last mouse pressed event.
   * The returned value is either <code>NONE</code>, or a combination of 
   * the <code>SHIFT</code>, <code>CONTROL</code> and <code>META</code> 
   * (for the <em>Alt</em> key) constant flags.
   * @return      the modifier keys state as an int value.
   */
  public int buttonState() {
    Thread.yield();
    return drawing.getButtonState();
  }

// KeyBoard

  /**
   * Checks whether the char, corresponding to the last keyboard event 
   * occured in the Drawing window, is still available.
   * @return      <code>true</code> if any char available; 
   *              <code>false</code> otherwise.
   */
  public boolean keyPressed() {
    Thread.yield();
    return drawing.peekKey() != 0;
  }
  
  /**
   * Returns the char corresponding to the last keyboard event in the 
   * Drawing window.
   * If no char is available, will block until a new keyboard event occurs.
   * The char is made unavailable for further calls.
   * @return      the char.
   */
  public char getKey() {
    Thread.yield();
    return drawing.getKey();
  }

// Drawing context

  /**
   * Sets the current transfer mode, used for drawing lines and 
   * painting shapes, to be one of the two constant flags 
   * <code>PAT_COPY</code> or <code>PAT_XOR</code>.
   * The initial pen mode is <code>PAT_COPY</code>.
   * @param       mode  the specified paint mode.
   */
  public void penMode(int mode) {
    paint_mode = mode;
    setPaintMode(paint_mode, fore_color);
  }

  /**
   * Sets the dimensions of the rectangular pen, used for drawing lines 
   * and framed shapes, 
   * The initial pen size is <code>1x1</code>.
   * @param       width    the new width of the pen.
   * @param       height   the new height of the pen.
   */
  public void penSize(int width, int height) {
    pen_w = width;
    pen_h = height;
  }

  /**
   * Resets the initial state, ie. mode and size, of the pen.
   * The pen location is not changed.
   * @see         #penMode(int)
   * @see         #penSize(int, int)
   */
  public void penNormal() {
    penMode(PAT_COPY);
//  penPat(black);
    penSize(1, 1);
  }

  /**
   * Sets the current pen color, used for drawing lines or text and painting shapes, 
   * as specified by the given <code>java.awt.Color</code> object.
   * The initial pen color is <code>java.awt.Color.black</code>.
   * @param       color  the Color object.
   */
  public void foreColor(Color color) {
    if (color == null )
      fore_color = Color.black;
    else
      fore_color = color;
    setPaintMode(paint_mode, fore_color);
  }

  /**
   * Sets the current pen color, used for drawing lines or text and painting 
   * shapes, to be one of the height constant flags :
   *    <code>BLACK_COLOR</code>,
   *    <code>WHITE_COLOR</code>,
   *    <code>RED_COLOR</code>,
   *    <code>GREEN_COLOR</code>,
   *    <code>BLUE_COLOR</code>,
   *    <code>CYAN_COLOR</code>,
   *    <code>MAGENTA_COLOR</code> or
   *    <code>YELLOW_COLOR</code>.
   * The initial pen color is as specified by <code>BLACK_COLOR</code>.
   * @param       color  the specified color.
   */
  public void foreColor(int color) {
    foreColor(switchColor(color));
  }
  
  /**
   * Sets the current pen color, used for drawing lines or text and painting
   * shapes, as specified by the given <code>RGBColor</code> object.
   * @param       color  the RGBColor object.
   */
  public void RGBForeColor(RGBColor color) {
    foreColor(color.getColor());
  }

  /**
   * Sets the current background color, used when erasing or inverting, 
   * as specified by the given <code>java.awt.Color</code> object.
   * The initial background color is <code>java.awt.Color.white</code>.
   * @param       color  the Color object.
   */
  public void backColor(Color color) {
    if (color == null )
      back_color = Color.white;
    else
      back_color = color;
    setPaintMode(paint_mode, fore_color);
  }

  /**
   * Sets the current background color, used when erasing or inverting, 
   * to be one of the height constant flags :
   *    <code>BLACK_COLOR</code>,
   *    <code>WHITE_COLOR</code>,
   *    <code>RED_COLOR</code>,
   *    <code>GREEN_COLOR</code>,
   *    <code>BLUE_COLOR</code>,
   *    <code>CYAN_COLOR</code>,
   *    <code>MAGENTA_COLOR</code> or
   *    <code>YELLOW_COLOR</code>.
   * The initial background color is as specified by <code>WHITE_COLOR</code>.
   * @param       color  the specified color.
   */
  public void backColor(int color) {
    backColor(switchColor(color));
  }
  
  /**
   * Sets the current background color, used when erasing or inverting, 
   * as specified by the given <code>RGBColor</code> object.
   * @param       color  the RGBColor object.
   */
  public void RGBBackColor(RGBColor color) {
    backColor(color.getColor());
  }

  /**
   * Returns the current pen location (relative to the attached DrawingFrame)
   * as a Point object.
   * @return      the Point object.
   * @see         Point
   */
  public Point getPen() {
    return new Point(current_x, current_y);
  }

  /**
   * Sets the coordinates of the pen (relative to the Drawing window) to the 
   * specified location.
   * No drawing is performed.
   * @param       h  the horizontal coordinate of the new location.
   * @param       v  the vertical coordinate of the new location.
   */
  public void moveTo(int h, int v) {
    current_x = h;
    current_y = v;
  }

  /**
   * Translates the coordinates of the pen by the specified displacement 
   * vector.
   * No drawing is performed.
   * @param       dh  the horizontal displacement.
   * @param       dv  the vertical displacement.
   */
  public void move(int dh, int dv) {
    current_x += dh;
    current_y += dv;
  }

// Drawing lines

  /**
   * Draws a line from the current pen location to the location that is 
   * at distance of dh horizontally and dv vertically.
   * The pen location becomes this new location.
   * @param       dh  the horizontal displacement.
   * @param       dv  the vertical displacement.
   * @see         #penMode(int)
   * @see         #penSize(int, int)
   * @see         #foreColor(java.awt.Color)
   */
  public void line(int dh, int dv) {
    if ( (pen_w == 1) && (pen_h == 1) )
      thinLine(dh, dv);
    else
      thickLine(dh, dv);
    move(dh, dv);
  }

  /**
   * Draws a line from the current pen location to the location that is 
   * specified by h and v (in coordinates relative to the Drawing window).
   * The pen location becomes this new location.
   * @param       h  the horizontal coordinate of the new location.
   * @param       v  the vertical coordinate of the new location.
   * @see         #penMode(int)
   * @see         #penSize(int, int)
   * @see         #foreColor(java.awt.Color)
   */
  public void lineTo(int h, int v) {
    line(h-current_x, v-current_y);
  }

  /**
   * Draws a line from the location that is specified by x1 and y1 to 
   * the location that is specified by x2 and y2 (in coordinates relative 
   * to the Drawing window).
   * The pen location becomes the second location.
   * @param       x1  the horizontal coordinate of the first location.
   * @param       y1  the vertical coordinate of the first location.
   * @param       x2  the horizontal coordinate of the second location.
   * @param       y2  the vertical coordinate of the second location.
   * @see         #penMode(int)
   * @see         #penSize(int, int)
   * @see         #foreColor(java.awt.Color)
   */
  public void drawLine(int x1, int y1, int x2, int y2) {
    moveTo(x1, y1);
    lineTo(x2, y2);
  }

// Shapes
  
  /**
   * Draws an outline just inside the specified rectangle.
   * The pen location is not changed.
   * @param       r  a Rect object that specifies the rectangle to be framed.
   * @see         Rect
   * @see         #penMode(int)
   * @see         #penSize(int, int)
   * @see         #foreColor(java.awt.Color)
   */
  public void frameRect(Rect r) {
    if ( r.emptyRect() )
      return;
    if ( (r.right - r.left <= 2*pen_w) || (r.bottom - r.top <= 2*pen_h) )
      paintRect(r);
    else {
      int save_x = current_x;
      int save_y = current_y;
      drawLine(r.left, r.top, r.right - 2*pen_w, r.top);
      drawLine(r.right - pen_w, r.top, r.right - pen_w, r.bottom - 2*pen_h);
      drawLine(r.right - pen_w, r.bottom - pen_h, 
               r.left + pen_w, r.bottom - pen_h);
      drawLine(r.left, r.bottom - pen_h, r.left, r.top + pen_h);
      moveTo(save_x, save_y);
    }
  }
  
  /**
   * Paints inside the specified rectangle.
   * @param       r  a Rect object that specifies the rectangle to be painted.
   * @see         Rect
   * @see         #penMode(int)
   * @see         #foreColor(java.awt.Color)
   */
  public void paintRect(Rect r) {
    floodRect(r);
  }

  /**
   * Paints inside the specified rectangle, using the background color.
   * @param       r  a Rect object that specifies the rectangle to be erased.
   * @see         Rect
   * @see         #backColor(java.awt.Color)
   */
  public void eraseRect(Rect r) {
    setPaintMode(PAT_COPY, back_color);
    floodRect(r); 
    setPaintMode(paint_mode, fore_color);
  }

  /**
   * Inverts pixels inside the specified rectangle.
   * Every white pixel becomes black and reciprocally.
   * Pixels of other colors are changed in an unpredictable but reversible 
   * manner.
   * @param       r  a Rect object that specifies the rectangle to be inverted.
   * @see         Rect
   */
  public void invertRect(Rect r) {
    setPaintMode(PAT_XOR, fore_color);
    floodRect(r); 
    setPaintMode(paint_mode, fore_color);
  }

  /**
   * Draws an outline just inside the oval that fits inside the 
   * specified rectangle.
   * The pen location is not changed.
   * @param       r  a Rect object that specifies the oval to be framed.
   * @see         Rect
   * @see         #penMode(int)
   * @see         #penSize(int, int)
   * @see         #foreColor(java.awt.Color)
   */
  public void frameOval(Rect r) {
    if ( r.emptyRect() )
      return;
    if ( (r.right - r.left <= 2*pen_w) || (r.bottom - r.top <= 2*pen_h) )
      paintOval(r);
    else {
      grafPort.drawArc(r.left, r.top,
                       r.right - r.left - 1, r.bottom - r.top - 1,
                       0, 360);
      exposeRect(r);
    }
  }
  
  /**
   * Paints inside the oval that fits inside the specified rectangle.
   * @param       r  a Rect object that specifies the oval to be painted.
   * @see         Rect
   * @see         #penMode(int)
   * @see         #foreColor(java.awt.Color)
   */
  public void paintOval(Rect r) {
    floodOval(r);
  }

  /**
   * Paints inside the oval that fits inside the specified rectangle, 
   * using the background color.
   * @param       r  a Rect object that specifies the oval to be erased.
   * @see         Rect
   * @see         #backColor(java.awt.Color)
   */
  public void eraseOval(Rect r) {
    setPaintMode(PAT_COPY, back_color);
    floodOval(r); 
    setPaintMode(paint_mode, fore_color);
  }

  /**
   * Inverts pixels inside the oval that fits inside the specified rectangle.
   * Every white pixel becomes black and reciprocally.
   * Pixels of other colors are changed in an unpredictable but reversible 
   * manner.
   * @param       r  a Rect object that specifies the oval to be inverted.
   * @see         Rect
   */
  public void invertOval(Rect r) {
    setPaintMode(PAT_XOR, fore_color);
    floodOval(r); 
    setPaintMode(paint_mode, fore_color);
  }

  /**
   * Paints inside the specified circle.
   * @param       x  the <em>x</em> coordinate of the circle.
   * @param       y  the <em>y</em> coordinate of the circle.
   * @param       r  the radius of the circle.
   * @see         #penMode(int)
   * @see         #foreColor(java.awt.Color)
   */
  public void paintCircle(int x, int y, int r) {
    ovalRect.setRect(x-r, y-r, x+r, y+r);
    floodOval(ovalRect);
  }

  /**
   * Inverts pixels inside the specified circle.
   * Every white pixel becomes black and reciprocally.
   * Pixels of other colors are changed in an unpredictable but reversible 
   * manner.
   * @param       x  the <em>x</em> coordinate of the circle.
   * @param       y  the <em>y</em> coordinate of the circle.
   * @param       r  the radius of the circle.
   */
  public void invertCircle(int x, int y, int r) {
    ovalRect.setRect(x-r, y-r, x+r, y+r);
    setPaintMode(PAT_XOR, fore_color);
    floodOval(ovalRect); 
    setPaintMode(paint_mode, fore_color);
  }

  /**
   * Draws an outline just inside the specified rounded-corner rectangle.
   * The pen location is not changed.
   * @param       r  a Rect object that specifies the rectangle to be framed.
   * @param       arcWidth  the horizontal diameter of curvature for the 
   *                corner.
   * @param       arcHeight  the vertical diameter of curvature for the corner.
   * @see         Rect
   * @see         #penMode(int)
   * @see         #penSize(int, int)
   * @see         #foreColor(java.awt.Color)
   */
  public void frameRoundRect(Rect r, int arcWidth, int arcHeight) {
    if ( r.emptyRect() )
      return;
    if ( (r.right - r.left <= 2*pen_w) || (r.bottom - r.top <= 2*pen_h) )
      paintRoundRect(r, arcWidth, arcHeight);
    else {
      grafPort.drawRoundRect(r.left, r.top, 
                             r.right - r.left, r.bottom - r.top, 
                             arcWidth, arcHeight);
      exposeRect(r);
    }
  }

  /**
   * Paints inside the specified rounded-corner rectangle.
   * @param       r  a Rect object that specifies the rectangle to be painted.
   * @param       arcWidth  the horizontal diameter of curvature for the 
   *                corner.
   * @param       arcHeight  the vertical diameter of curvature for the corner.
   * @see         Rect
   * @see         #penMode(int)
   * @see         #foreColor(java.awt.Color)
   */
  public void paintRoundRect(Rect r, int arcWidth, int arcHeight) {
    floodRoundRect(r, arcWidth, arcHeight);
  }

  /**
   * Paints inside the specified rounded-corner rectangle, 
   * using the background color.
   * @param       r  a Rect object that specifies the rectangle to be erased.
   * @param       arcWidth  the horizontal diameter of curvature for the 
   *                corner.
   * @param       arcHeight  the vertical diameter of curvature for the corner.
   * @see         Rect
   * @see         #backColor(java.awt.Color)
   */
  public void eraseRoundRect(Rect r, int arcWidth, int arcHeight) {
    setPaintMode(PAT_COPY, back_color);
    floodRoundRect(r, arcWidth, arcHeight);
    setPaintMode(paint_mode, fore_color);
  }

  /**
   * Inverts pixels inside the specified rounded-corner rectangle.
   * Every white pixel becomes black and reciprocally.
   * Pixels of other colors are changed in an unpredictable but reversible 
   * manner.
   * @param       r  a Rect object that specifies the rectangle to be inverted.
   * @param       arcWidth  the horizontal diameter of curvature for the 
   *                corner.
   * @param       arcHeight  the vertical diameter of curvature for the corner.
   * @see         Rect
   */
  public void invertRoundRect(Rect r, int arcWidth, int arcHeight) {
    setPaintMode(PAT_XOR, fore_color);
    floodRoundRect(r, arcWidth, arcHeight);
    setPaintMode(paint_mode, fore_color);
  }

  /**
   * Draws an arc of outline just inside the oval that fits inside the 
   * specified rectangle.
   * The startAngle parameter indicates where the arc begins and is 
   * treated mod 360.
   * The arcAngle parameters defines the extent of the arc.
   * The angles are given in degrees. A positive angle goes clockwise.
   * Zero degree is at l2 o'clock.
   * The pen location is not changed.
   * @param       r  a Rect object that specifies the arc to be framed.
   * @param       startAngle  indicates where the arc begins.
   * @param       arcAngle  defines the extent of the arc.
   * @see         Rect
   * @see         #penMode(int)
   * @see         #penSize(int, int)
   * @see         #foreColor(java.awt.Color)
   */
  public void frameArc(Rect r, int startAngle, int arcAngle) {
    if ( r.emptyRect() )
      return;
    if ( (r.right - r.left <= 2*pen_w) || (r.bottom - r.top <= 2*pen_h) )
      paintArc(r, startAngle, arcAngle);
    else {
      grafPort.drawArc(r.left, r.top, 
                       r.right - r.left - 1, r.bottom - r.top - 1,
                       90-startAngle, -arcAngle);
      exposeRect(r);
    }
  }

  /**
   * Paints inside a wedge of the oval that fits inside the specified 
   * rectangle.
   * The startAngle parameter indicates where the arc begins and is 
   * treated mod 360.
   * The arcAngle parameters defines the extent of the arc.
   * The angles are given in degrees. A positive angle goes clockwise.
   * Zero degree is at l2 o'clock.
   * @param       r  a Rect object that specifies the wedge to be painted.
   * @param       startAngle  indicates where the arc begins.
   * @param       arcAngle  defines the extent of the arc.
   * @see         Rect
   * @see         #penMode(int)
   * @see         #foreColor(java.awt.Color)
   */
  public void paintArc(Rect r, int startAngle, int arcAngle) {
    floodArc(r, startAngle, arcAngle);
  }

  /**
   * Paints inside a wedge of the oval that fits inside the specified 
   * rectangle, using the background color.
   * The startAngle parameter indicates where the arc begins and is 
   * treated mod 360.
   * The arcAngle parameters defines the extent of the arc.
   * The angles are given in degrees. A positive angle goes clockwise.
   * Zero degree is at l2 o'clock.
   * @param       r  a Rect object that specifies the wedge to be erased.
   * @param       startAngle  indicates where the arc begins.
   * @param       arcAngle  defines the extent of the arc.
   * @see         Rect
   * @see         #backColor(java.awt.Color)
   */
  public void eraseArc(Rect r, int startAngle, int arcAngle) {
    setPaintMode(PAT_COPY, back_color);
    floodArc(r, startAngle, arcAngle);
    setPaintMode(paint_mode, fore_color);
  }

  /**
   * Inverts pixels inside a wedge of the oval that fits inside the specified 
   * rectangle.
   * Every white pixel becomes black and reciprocally.
   * Pixels of other colors are changed in an unpredictable but reversible 
   * manner.
   * The startAngle parameter indicates where the arc begins and is 
   * treated mod 360.
   * The arcAngle parameters defines the extent of the arc.
   * The angles are given in degrees. A positive angle goes clockwise.
   * Zero degree is at l2 o'clock.
   * @param       r  a Rect object that specifies the wedge to be inverted.
   * @param       startAngle  indicates where the arc begins.
   * @param       arcAngle  defines the extent of the arc.
   * @see         Rect
   */
  public void invertArc(Rect r, int startAngle, int arcAngle) {
    setPaintMode(PAT_XOR, fore_color);
    floodArc(r, startAngle, arcAngle);
    setPaintMode(paint_mode, fore_color);
  }

  /**
   * Draws an outline of the specified polygon.
   * @param       points  an array of Point objects that specify the polygon 
   *                to be framed.
   * @param       pCount  the number of useful points.
   * @see         Point
   * @see         MacLib#newPointArray(int)
   * @see         #penMode(int)
   * @see         #penSize(int, int)
   * @see         #foreColor(java.awt.Color)
   */
  public void framePolygon(Point[] points, int pCount) {
    moveTo(points[0].h, points[0].v);
    for( int i=1; i<pCount; i++ )
      lineTo(points[i].h, points[i].v);
    lineTo(points[0].h, points[0].v);
  }

  /**
   * Paints inside the specified polygon.
   * The area inside the polygon is defined using the even-odd fill rule.
   * @param       points  an array of Point objects that specify the polygon 
   *                to be painted.
   * @param       pCount  the number of useful points.
   * @see         Point
   * @see         MacLib#newPointArray(int)
   * @see         #penMode(int)
   * @see         #foreColor(java.awt.Color)
   */
  public void paintPolygon(Point[] points, int pCount) {
    floodPoly(points, pCount);
  }

  /**
   * Paints inside the specified polygon, using the background color.
   * The area inside the polygon is defined using the even-odd fill rule.
   * @param       points  an array of Point objects that specify the polygon 
   *                to be erased.
   * @param       pCount  the number of useful points.
   * @see         Point
   * @see         MacLib#newPointArray(int)
   * @see         #backColor(java.awt.Color)
   */
  public void erasePolygon(Point[] points, int pCount) {
    setPaintMode(PAT_COPY, back_color);
    floodPoly(points, pCount);
    setPaintMode(paint_mode, fore_color);
  }

  /**
   * Inverts pixels inside the specified polygon.
   * The area inside the polygon is defined using the even-odd fill rule.
   * @param       points  an array of Point objects that specify the polygon 
   *                to be erased.
   * @param       pCount  the number of useful points.
   * @see         Point
   * @see         MacLib#newPointArray(int)
   */
  public void invertPolygon(Point[] points, int pCount) {
    setPaintMode(PAT_XOR, fore_color);
    floodPoly(points, pCount);
    setPaintMode(paint_mode, fore_color);
  }

// Text
  
  /**
   * Returns the width in pixels of the given text string.
   * This value is added to the pen horizontal coordinate when the 
   * string is drawn.
   * @param       s  the string to be measured.
   * @return      the width of the specified string.
   * @see         #drawString(String)
   */
  public int stringWidth(String s) {
    return metrics.stringWidth(s);
  }

  /**
   * Returns the width in pixels of the specified text string.
   * This value is added to the pen horizontal coordinate when the 
   * specified text is drawn.
   * @param       textBuf  the array of characters that stores the text.
   * @param       firstByte  indicates where the measured text begins.
   * @param       byteCount  indicates the number of characters to be measured.
   * @return      the width of the specified text.
   * @see         #drawText(char[], int, int)
   */
  public int textWidth(char textBuf[], int firstByte, int byteCount) {
	return metrics.charsWidth(textBuf, firstByte, byteCount);
  }
  
  /**
   * Returns the width in pixels of the specified character.
   * This value is added to the pen horizontal coordinate when the 
   * char is drawn.
   * @param       c  the character to be measured text begins.
   * @return      the width of the specified character.
   * @see         #drawChar(char)
   */
  public int charWidth(char c) {
    return metrics.charWidth(c);
  }

  /**
   * Draws the given text string.
   * The string is placed beginning at the current pen location and 
   * extending right.
   * The pen location ends up to the right of the last character in the string.
   * @param       s  the string to be drawn.
   * @see         #moveTo(int, int)
   * @see         #foreColor(java.awt.Color)
   */
  public void drawString(String s) {
    int start_x = current_x;
    setPaintMode(PAT_COPY, fore_color);
    grafPort.drawString(s, current_x, current_y);
    setPaintMode(paint_mode, fore_color);
    move(metrics.stringWidth(s), 0);
    drawing.doExpose(start_x, current_y-metrics.getMaxAscent(), 
                     current_x, current_y+metrics.getMaxDescent());
  }

  /**
   * Draws the specified text string.
   * The text is placed beginning at the current pen location and 
   * extending right.
   * The pen location ends up to the right of the last character in the text.
   * @param       textBuf  the array of characters that stores the text.
   * @param       firstByte  indicates where the drawn text begins.
   * @param       byteCount  indicates the number of characters to be drawn.
   * @see         #moveTo(int, int)
   * @see         #foreColor(java.awt.Color)
   */
  public void drawText(char textBuf[], int firstByte, int byteCount) {
    drawString(new String(textBuf, firstByte, byteCount));
  }
  
  /**
   * Draws the specified character.
   * The character is placed beginning at the current pen location and 
   * extending right.
   * The pen location ends up to the right of the character.
   * @param       c  the character to be measured text begins.
   * @param       textBuf  the array of characters that stores the text.
   * @param       firstByte  indicates where the drawn text begins.
   * @param       byteCount  indicates the number of characters to be drawn.
   * @see         #moveTo(int, int)
   * @see         #foreColor(java.awt.Color)
   */
  public void drawChar(char c) {
    char[] t = { c };
	drawText(t, 0, 1);
  }

// Divers
  
}  // end class GrafPort
