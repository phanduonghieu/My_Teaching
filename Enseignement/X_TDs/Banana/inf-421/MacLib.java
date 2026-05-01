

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
 * This class implements QuickDraw-like drawing routines.
 * @version  24 nov 1998
 * @author   Philippe Chassignet, Ecole Polytechnique
 * @see      DrawingFrame
 */
public class MacLib {

  /**
   * Used to specify the normal paint mode.
   * @see      #penMode(int)
   */
  public static final int patCopy =  GrafPort.PAT_COPY;

  /**
   * Used to specify the XOR paint mode.
   * @see      #penMode(int)
   */
  public static final int patXor  = GrafPort.PAT_XOR;

  /**
   * Used to specify the black paint color.
   * @see      #foreColor(int)
   */
  public static final int blackColor = GrafPort.BLACK_COLOR;

  /**
   * Used to specify the white paint color.
   * @see      #foreColor(int)
   */
  public static final int whiteColor = GrafPort.WHITE_COLOR;

  /**
   * Used to specify the red paint color.
   * @see      #foreColor(int)
   */
  public static final int redColor = GrafPort.RED_COLOR;

  /**
   * Used to specify the green paint color.
   * @see      #foreColor(int)
   */
  public static final int greenColor = GrafPort.GREEN_COLOR;

  /**
   * Used to specify the blue paint color.
   * @see      #foreColor(int)
   */
  public static final int blueColor = GrafPort.BLUE_COLOR;

  /**
   * Used to specify the cyan paint color.
   * @see      #foreColor(int)
   */
  public static final int cyanColor = GrafPort.CYAN_COLOR;

  /**
   * Used to specify the magenta paint color.
   * @see      #foreColor(int)
   */
  public static final int magentaColor = GrafPort.MAGENTA_COLOR;

  /**
   * Used to specify the yellow paint color.
   * @see      #foreColor(int)
   */
  public static final int yellowColor = GrafPort.YELLOW_COLOR;

  /**
   * Used to specify no modifier in the button state .
   * @see      #buttonState()
   */
  public static final int NONE = DrawingFrame.NONE;
  public static final int none = NONE;

  /**
   * Used to encode the shift modifier in the button state.
   * @see      #buttonState()
   */
  public static final int SHIFT = DrawingFrame.SHIFT;
  public static final int shift = SHIFT;

  /**
   * Used to encode the control modifier in the button state.
   * @see      #buttonState()
   */
  public static final int CONTROL = DrawingFrame.CONTROL;
  public static final int control = CONTROL;

  /**
   * Used to encode the meta modifier in the button state.
   * @see      #buttonState()
   */
  public static final int META = DrawingFrame.META;
  public static final int meta = META;

  /**
   * The seed value used by random and which initQuickDraw initializes to 1.
   * It must be set to a different value in order to start a different random 
   * sequence.
   * @see         #random()
   */
  public static int randSeed = 1;
  
  /* interface with the DrawingFrame */
  private static GrafPort Drawing = null;
  private static Dispatcher dispatcher = null;

  /* interface with the external console */
  private static Frame Text = null;

// procedural interface for Points

  /**
   * Sets the coordinates of the given point to the specified location.
   * @param       p  the modified Point object.
   * @param       h  the <em>h</em> coordinate of the new location.
   * @param       v  the <em>v</em> coordinate of the new location.
   * @see         Point
   */
  public static void setPt(Point p, int h, int v) {
    p.setPt(h, v);
  }
  public static void SetPt(Point p, int h, int v) {
    setPt(p, h, v);
  }

  /**
   * Translates the second given point by the displacement vector specified 
   * as the first given point.
   * Adds the coordinates of point <code>src</code> 
   * to the coordinates of point <code>dst</code>.
   * @param       src  the Point object used as a vector to specify the 
   *                   displacement.
   * @param       dst  the modified Point object.
   * @see         Point
   */
  public static void addPt(Point src, Point dst) {
    dst.addPt(src);
  }
  public static void AddPt(Point src, Point dst) {
    addPt(src, dst);
  }

  /**
   * Translates the second given point by the displacement vector specified 
   * as the inverse of the first given point.
   * Subtracts the coordinates of point <code>src</code> 
   * from the coordinates of point <code>dst</code>.
   * @param       src  the Point object used as a vector to specify the 
   *                   displacement.
   * @param       dst  the modified Point object.
   * @see         Point
   */
  public static void subPt(Point src, Point dst) {
    dst.subPt(src);
  }
  public static void SubPt(Point src, Point dst) {
    subPt(src, dst);
  }

  /**
   * Determines whether the two given points have the same coordinates.
   * @param       p1  the first Point object.
   * @param       p2  the second Point object to compare with.
   * @return      <code>true</code> if both points have same coordinates; 
   *              <code>false</code> otherwise.
   * @see         Point
   */
  public static boolean equalPt(Point p1, Point p2) {
    return p1.equalPt(p2);
  }
  public static boolean EqualPt(Point p1, Point p2) {
    return equalPt(p1, p2);
  }

// Points array allocation

  /**
   * Allocates an new array of also allocated Point objects, which is useful 
   * for specifying polygonal shapes. 
   * @param       pCount  the number of Point objects in the array.
   * @see         Point
   * @see         #framePolygon(Point[], int)
   * @see         #paintPolygon(Point[], int)
   * @see         #erasePolygon(Point[], int)
   * @see         #invertPolygon(Point[], int)
   */
  public static Point[] newPointArray(int pCount) {
    Point[] points = new Point[pCount];
    for (int i = 0; i < pCount; i++)
      points[i] = new Point();
    return points;
  }

// procedural interface for Rects

  /**
   * Sets the coordinates of the given rectangle as specified.
   * @param       r  the modified Rect object.
   * @param       left  the new <em>left</em> coordinate.
   * @param       top  the new <em>top</em> coordinate.
   * @param       right  the new <em>right</em> coordinate.
   * @param       bottom  the new <em>bottom</em> coordinate.
   * @see         Rect
   */
  public static void setRect(Rect r, int left, int top, int right, int bottom) {
    r.setRect(left, top, right, bottom);
  }
  public static void SetRect(Rect r, int left, int top, int right, int bottom) {
    setRect(r, left, top, right, bottom);
  }

  /**
   * Sets the coordinates of the given rectangle to the smallest one which 
   * encloses the two given points.
   * @param       p1  the first Point object used to specify the coordinates.
   * @param       p2  the second Point object used to specify the coordinates.
   * @param       dst  the modified Rect object.
   * @see         Point
   * @see         Rect
   */
  public static void pt2Rect(Point p1, Point p2, Rect dst) {
    dst.pt2Rect(p1, p2);
  }
  public static void Pt2Rect(Point p1, Point p2, Rect dst) {
    pt2Rect(p1, p2, dst);
  }

  /**
   * Translates the given rectangle by the specified displacement.
   * Adds <code>dh</code> to each horizontal coordinate and <code>dv</code> 
   * to each vertical coordinate.
   * @param       r  the modified Rect object.
   * @param       dh  the horizontal displacement.
   * @param       dv  the vertical displacement.
   * @see         Rect
   */
  public static void offsetRect(Rect r, int dh, int dv) {
    r.offsetRect(dh, dv);
  }
  public static void OffsetRect(Rect r, int dh, int dv) {
    offsetRect(r, dh, dv);
  }

  /**
   * Shrinks or expands the given rectangle by the specified amounts.
   * Adds <code>dh</code> to the left coordinate and 
   * subtracts <code>dh</code> from the right coordinate.
   * Adds <code>dv</code> to the top coordinate and 
   * subtracts <code>dv</code> from the bottom coordinate.
   * @param       r  the modified Rect object.
   * @param       dh  the horizontal displacement.
   * @param       dv  the vertical displacement.
   * @see         Rect
   */
  public static void insetRect(Rect r, int dh, int dv) {
    r.insetRect(dh, dv);
  }
  public static void InsetRect(Rect r, int dh, int dv) {
    insetRect(r, dh, dv);
  }

  /**
   * Sets the coordinates of the third given rectangle to the smallest one 
   * which encloses the two first given rectangles.
   * @param       src1  the first Rect object used to specify the 
   *                    coordinates.
   * @param       src2  the second Rect object used to specify the 
   *                    coordinates.
   * @param       dst  the modified Rect object.
   * @see         Rect
   */
  public static void unionRect(Rect src1, Rect src2, Rect dst) {
    dst.unionRect(src1, src2);
  }
  public static void UnionRect(Rect src1, Rect src2, Rect dst) {
    unionRect(src1, src2, dst);
  }

  /**
   * Determines whether the two given rectangles have the same 
   * coordinates.
   * @param       r1  the first Rect object.
   * @param       r2  the second Rect object to compare with.
   * @return      <code>true</code> if both rectangles have same coordinates; 
   *              <code>false</code> otherwise.
   * @see         Rect
   */
  public static boolean equalRect(Rect r1, Rect r2) {
    return r1.equalRect(r2);
  }
  public static boolean EqualRect(Rect r1, Rect r2) {
    return EqualRect(r1, r2);
  }

  /**
   * Sets the coordinates of the third given rectangle to the rectangle 
   * that is the intersection of the two first given rectangles.
   * Determines also whether they indeed intersect. Rectangles that "touch" 
   * at a line or a point are not considered intersecting.
   * If the rectangles do not intersect, the third rectangle is set to 
   * <code>(0,0,0,0)</code>.
   * @param       src1  the first Rect object used to specify the 
   *                    coordinates.
   * @param       src2  the second Rect object used to specify the 
   *                    coordinates.
   * @param       dst  the modified Rect object.
   * @return      <code>true</code> if the two rectangles really intersect;
   *              <code>false</code> otherwise.
   * @see         Rect
   */
  public static boolean sectRect(Rect src1, Rect src2, Rect dst) {
    return dst.sectRect(src1, src2);
  }
  public static boolean SectRect(Rect src1, Rect src2, Rect dst) {
    return sectRect(src1, src2, dst);
  }

  /**
   * Determines whether the pixel below and to the right of the given point 
   * is enclosed in the given rectangle.
   * @param       pt  the Point object.
   * @param       r  the Rect object to check with.
   * @return      <code>true</code> if so; <code>false</code> otherwise.
   * @see         Point
   * @see         Rect
   */
  public static boolean ptInRect(Point pt, Rect r) {
    return r.ptInRect(pt);
  }
  public static boolean PtInRect(Point pt, Rect r) {
    return PtInRect(pt, r);
  }

  /**
   * Determines whether the given rectangle is empty or not.
   * A rectangle is considered empty if the bottom coordinate is equal to 
   * or less than the top or the right coordinate is equal to or less 
   * than the left.
   * @param       r  the Rect object.
   * @return      <code>true</code> if so; <code>false</code> otherwise.
   * @see         Rect
   */
  public static boolean emptyRect(Rect r) {
    return r.emptyRect();
  }
  public static boolean EmptyRect(Rect r) {
    return emptyRect(r);
  }

// Init

  MacLib() { System.err.println("new MacLib() !"); }

  public static void initMacLib() {
  }
  
  /**
   * Initializes the DrawingFrame and others MacLib ressources, just once.
   */
  private synchronized static final void initDrawing() {
    if ( Drawing == null ) {
      Drawing = new GrafPort();
    }
  }

  /**
   * Initializes a MacLib session.
   */
  public static void initQuickDraw() {
//    System.gc();
//    System.runFinalization();
    initDrawing();
    Drawing.reset();
    randSeed = 1;
  }
  public static void InitQuickDraw() {
    initQuickDraw();
  }

  /**
   * Launchs a concurrent thread for events dispatching in order to prevent 
   * dead-lock when the AWT EventDispatchThread is calling any of MacLib 
   * event routines.
   */

  /*
    It should be something like:
    
    EventDispatchThread dt = null;
    if ( Thread.currentThread() instanceof EventDispatchThread ) {
	  dt = new EventDispatchThread("AWT-Dispatch-Proxy", Toolkit.getEventQueue());
      dt.start();
    }
    
    as for modal dialog, but EventDispatchThread is private to java.awt.
  */
  private synchronized static void checkEventDispatcher() {
    if ( Thread.currentThread().getName().indexOf("AWT") >= 0 )
      if ( dispatcher == null ) {
        dispatcher = new Dispatcher();
        dispatcher.start();
      }
  }

  /**
   * Disposes of the DrawingFrame and associated objects.
   */
  public synchronized static void dispose() {
    if ( dispatcher != null ) {
      dispatcher.stop();
      dispatcher = null;
    }
    Drawing.dispose();
    Drawing = null;
    Text = null;
  }

// Windows

  /**
   * Defines the given grafPort as the current Drawing window.
   * @param       drawing  a GrafPort object.
   * @see         #getPort
   * @see         GrafPort
   */
  public static void setPort(GrafPort drawing) {
    Drawing = drawing;
  }
  public static void SetPort(GrafPort drawing) {
    Drawing = drawing;
  }

  /**
   * Returns the grafPort associated to the current Drawing window.
   * @return      a GrafPort object.
   * @see         #setPort
   * @see         GrafPort
   */
  public static GrafPort getPort() {
    return Drawing;
  }
  public static GrafPort GetPort() {
    return Drawing;
  }

  /**
   * Defines the given external frame as the current Text window.
   * @param       text  a Frame object.
   */
  public static void setText(Frame text) {
    Text = text;
  }

  /**
   * Sets the bounds of the Drawing window.
   * @param       r  a Rect object that specifies the new screen coordinates.
   * @see         Rect
   */
  public static void setDrawingRect(Rect r) {
    Drawing.setDrawingRect(r);
  }
  public static void SetDrawingRect(Rect r) {
    Drawing.setDrawingRect(r);
  }

  /**
   * Sets the bounds of the Text window.
   * @param       r  a Rect object that specifies the new screen coordinates.
   * @see         Rect
   */
  public static void setTextRect(Rect r) {
    if ( Text != null ) {
      Insets in = Text.getInsets();
      Text.setBounds(r.left - in.left, r.top - in.top, 
                     r.right - r.left + in.left + in.right, 
                     r.bottom - r.top + in.bottom + in.top);
      Text.validate();
    }
  }
  public static void SetTextRect(Rect r) {
    setTextRect(r);
  }


  /**
   * Gets the bounds of the Drawing window.
   * @param       r  a Rect object filled with the screen coordinates.
   * @see         Rect
   */
  public static void getDrawingRect(Rect r) {
    r.setRect(Drawing.getDrawingRect());
  }
  public static void GetDrawingRect(Rect r) {
    r.setRect(Drawing.getDrawingRect());
  }

  /**
   * Gets the bounds of the Text window.
   * @param       r  a Rect object filled with the screen coordinates.
   * @see         Rect
   */
  public static void getTextRect(Rect r) {
    if ( Text != null ) {
      Rectangle b = Text.getBounds();
      Insets in = Text.getInsets();
      r.setRect(b.x + in.left, b.y + in.top, 
                b.x + b.width - in.right, 
                b.y + b.height - in.bottom);
    }
  }
  public static void GetTextRect(Rect r) {
    getTextRect(r);
  }

  /**
   * Makes the Drawing window visible and brings it to the front.
   */
  public static void showDrawing() {
    Drawing.showDrawing();
  }
  public static void ShowDrawing() {
    Drawing.showDrawing();
  }

  /**
   * Makes the Text window visible and brings it to the front.
   */
  public static void showText() {
    if ( Text != null )
      Text.setVisible(true);
  }
  public static void ShowText() {
    showText();
  }

  /**
   * Hides both the Drawing and Text windows.
   */
  public static void hideAll() {
    Drawing.hideDrawing();
    if ( Text != null )
      Text.setVisible(false);
  }
  public static void HideAll() {
    hideAll();
  }

// Mouse

  /**
   * Returns the state of the mouse button.
   * @return      <code>true</code> if the button is currently down after 
   *                being pressed in the Drawing window;
   *              <code>false</code> otherwise.
   */
  public static boolean button() {
    return Drawing.button();
  }
  public static boolean Button() {
    return Drawing.button();
  }

  /**
   * Waits until the mouse button is pressed in the Drawing window.
   */
  public static void waitClickDown() {
    Drawing.waitClickDown();
  }
  public static void WaitClickDown() {
    Drawing.waitClickDown();
  }

  /**
   * Waits until the mouse button is released after being pressed in the 
   * Drawing window.
   */
  public static void waitClickUp() {
    Drawing.waitClickUp();
  }
  public static void WaitClickUp() {
    Drawing.waitClickUp();
  }

  /**
   * Stores the current mouse location (relative to the Drawing window) in 
   * the given point.
   * @param       p  the modified Point object.
   * @see         Point
   */
  public static void getMouse(Point p) {
    p.setPt(Drawing.getMouse());
  }
  public static void GetMouse(Point p) {
    p.setPt(Drawing.getMouse());
  }

  /**
   * Waits until the mouse button is pressed and then released in the Drawing 
   * window.
   * Stores the mouse location (relative to the Drawing window) at the 
   * release time in the given point.
   * @param       p  the modified Point object.
   * @see         Point
   */
  public static void getClick(Point p) {
    p.setPt(Drawing.getClick());
  }
  public static void GetClick(Point p) {
    p.setPt(Drawing.getClick());
  }

  /**
   * Waits until the mouse button is released, after being pressed, or until 
   * the mouse location is dragged.
   * Stores the issued mouse location (relative to the Drawing window) in 
   * the given point.
   * @param       p  the modified Point object.
   * @see         Point
   */
  public static boolean trackMouse(Point p) {
    return Drawing.trackMouse(p);
  }
  public static boolean TrackMouse(Point p) {
    return Drawing.trackMouse(p);
  }

  
  /**
   * Returns the int value that describes the modifier keys state at the 
   * time of the last mouse pressed event.
   * The returned value is either <code>NONE</code>, or a combination of 
   * the <code>SHIFT</code>, <code>CONTROL</code> and <code>META</code> 
   * (for the <em>Alt</em> key) constant flags.
   * @return      the modifier keys state as an int value.
   */
  public static int buttonState() {
    return Drawing.buttonState();
  }
  public static int ButtonState() {
    return Drawing.buttonState();
  }

// KeyBoard

  /**
   * Checks whether the char, corresponding to the last keyboard event 
   * occured in the Drawing window, is still available.
   * @return      <code>true</code> if any char available; 
   *              <code>false</code> otherwise.
   */
  public static boolean keyPressed() {
    return Drawing.keyPressed();
  }
  public static boolean KeyPressed() {
    return Drawing.keyPressed();
  }
  
  /**
   * Returns the char corresponding to the last keyboard event in the 
   * Drawing window.
   * If no char is available, will block until a new keyboard event occurs.
   * The char is made unavailable for further calls.
   * @return      the char.
   */
  public static char getKey() {
    return Drawing.getKey();
  }
  public static char GetKey() {
    return Drawing.getKey();
  }

// Drawing context

  /**
   * Sets the current transfer mode, used for drawing lines and 
   * painting shapes, to be one of the two constant flags 
   * <code>PAT_COPY</code> or <code>PAT_XOR</code>.
   * The initial pen mode is <code>PAT_COPY</code>.
   * @param       mode  the specified paint mode.
   */
  public static void penMode(int mode) {
    Drawing.penMode(mode);
  }
  public static void PenMode(int mode) {
    Drawing.penMode(mode);
  }

  /**
   * Sets the dimensions of the rectangular pen, used for drawing lines 
   * and framed shapes, 
   * The initial pen size is <code>1x1</code>.
   * @param       width    the new width of the pen.
   * @param       height   the new height of the pen.
   */
  public static void penSize(int width, int height) {
    Drawing.penSize(width, height);
  }
  public static void PenSize(int width, int height) {
    Drawing.penSize(width, height);
  }

  /**
   * Resets the initial state, ie. mode and size, of the pen.
   * The pen location is not changed.
   * @see         #penMode(int)
   * @see         #penSize(int, int)
   */
  public static void penNormal() {
    Drawing.penNormal();
  }
  public static void PenNormal() {
    Drawing.penNormal();
  }

  /**
   * Sets the current pen color, used for drawing lines or text and painting shapes, 
   * as specified by the given <code>java.awt.Color</code> object.
   * The initial pen color is <code>java.awt.Color.black</code>.
   * @param       color  the Color object.
   */
  public static void foreColor(Color color) {
    Drawing.foreColor(color);
  }

  /**
   * Sets the current pen color, used for drawing lines or text and painting shapes, 
   * to be one of the height constant flags :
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
  public static void foreColor(int color) {
    Drawing.foreColor(color);
  }
  public static void ForeColor(int color) {
    Drawing.foreColor(color);
  }
  
  /**
   * Sets the current pen color, used for drawing lines or text and painting shapes, 
   * as specified by the given <code>RGBColor</code> object.
   * @param       color  the RGBColor object.
   */
  public static void RGBForeColor(RGBColor color) {
    Drawing.RGBForeColor(color);
  }

  /**
   * Sets the current background color, used when erasing or inverting, 
   * as specified by the given <code>java.awt.Color</code> object.
   * The initial background color is <code>java.awt.Color.white</code>.
   * @param       color  the Color object.
   */
  public static void backColor(Color color) {
    Drawing.backColor(color);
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
  public static void backColor(int color) {
    Drawing.backColor(color);
  }
  public static void BackColor(int color) {
    Drawing.backColor(color);
  }
  
  /**
   * Sets the current background color, used when erasing or inverting, 
   * as specified by the given <code>RGBColor</code> object.
   * @param       color  the RGBColor object.
   */
  public static void RGBBackColor(RGBColor color) {
    Drawing.RGBBackColor(color);
  }

  /**
   * Stores the current pen location (relative to the Drawing window) in 
   * the given point.
   * @param       p  the modified Point object.
   * @see         Point
   */
  public static void getPen(Point p) {
    p.setPt(Drawing.getPen());
  }
  public static void GetPen(Point p) {
    p.setPt(Drawing.getPen());
  }

  /**
   * Sets the coordinates of the pen (relative to the Drawing window) to the 
   * specified location.
   * No drawing is performed.
   * @param       h  the horizontal coordinate of the new location.
   * @param       v  the vertical coordinate of the new location.
   */
  public static void moveTo(int h, int v) {
    Drawing.moveTo(h, v);
  }
  public static void MoveTo(int h, int v) {
    Drawing.moveTo(h, v);
  }

  /**
   * Translates the coordinates of the pen by the specified displacement 
   * vector.
   * No drawing is performed.
   * @param       dh  the horizontal displacement.
   * @param       dv  the vertical displacement.
   */
  public static void move(int dh, int dv) {
    Drawing.move(dh, dv);
  }
  public static void Move(int dh, int dv) {
    Drawing.move(dh, dv);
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
  public static void line(int dh, int dv) {
    Drawing.line(dh, dv);
  }
  public static void Line(int dh, int dv) {
    Drawing.line(dh, dv);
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
  public static void lineTo(int h, int v) {
    Drawing.lineTo(h, v);
  }
  public static void LineTo(int h, int v) {
    Drawing.lineTo(h, v);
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
  public static void drawLine(int x1, int y1, int x2, int y2) {
    Drawing.drawLine(x1, y1, x2, y2);
  }
  public static void DrawLine(int x1, int y1, int x2, int y2) {
    Drawing.drawLine(x1, y1, x2, y2);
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
  public static void frameRect(Rect r) {
    Drawing.frameRect(r);
  }
  public static void FrameRect(Rect r) {
    Drawing.frameRect(r);
  }
  
  /**
   * Paints inside the specified rectangle.
   * @param       r  a Rect object that specifies the rectangle to be painted.
   * @see         Rect
   * @see         #penMode(int)
   * @see         #foreColor(java.awt.Color)
   */
  public static void paintRect(Rect r) {
    Drawing.paintRect(r);
  }
  public static void PaintRect(Rect r){
    Drawing.paintRect(r);
  }

  /**
   * Paints inside the specified rectangle, using the background color.
   * @param       r  a Rect object that specifies the rectangle to be erased.
   * @see         Rect
   * @see         #backColor(java.awt.Color)
   */
  public static void eraseRect(Rect r) {
    Drawing.eraseRect(r); 
  }
  public static void EraseRect(Rect r) {
    Drawing.eraseRect(r); 
  }

  /**
   * Inverts pixels inside the specified rectangle.
   * Every white pixel becomes black and reciprocally.
   * Pixels of other colors are changed in an unpredictable but reversible manner.
   * @param       r  a Rect object that specifies the rectangle to be inverted.
   * @see         Rect
   */
  public static void invertRect(Rect r) {
    Drawing.invertRect(r); 
  }
  public static void InvertRect(Rect r) {
    Drawing.invertRect(r); 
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
  public static void frameOval(Rect r) {
    Drawing.frameOval(r);
  }
  public static void FrameOval(Rect r) {
    Drawing.frameOval(r);
  }
  
  /**
   * Paints inside the oval that fits inside the specified rectangle.
   * @param       r  a Rect object that specifies the oval to be painted.
   * @see         Rect
   * @see         #penMode(int)
   * @see         #foreColor(java.awt.Color)
   */
  public static void paintOval(Rect r) {
    Drawing.paintOval(r);
  }
  public static void PaintOval(Rect r) {
    Drawing.paintOval(r);
  }

  /**
   * Paints inside the oval that fits inside the specified rectangle, 
   * using the background color.
   * @param       r  a Rect object that specifies the oval to be erased.
   * @see         Rect
   * @see         #backColor(java.awt.Color)
   */
  public static void eraseOval(Rect r) {
    Drawing.eraseOval(r); 
  }
  public static void EraseOval(Rect r) {
    Drawing.eraseOval(r); 
  }

  /**
   * Inverts pixels inside the oval that fits inside the specified rectangle.
   * Every white pixel becomes black and reciprocally.
   * Pixels of other colors are changed in an unpredictable but reversible manner.
   * @param       r  a Rect object that specifies the oval to be inverted.
   * @see         Rect
   */
  public static void invertOval(Rect r) {
    Drawing.invertOval(r); 
  }
  public static void InvertOval(Rect r) {
    Drawing.invertOval(r); 
  }

  /**
   * Paints inside the specified circle.
   * @param       x  the <em>x</em> coordinate of the circle.
   * @param       y  the <em>y</em> coordinate of the circle.
   * @param       r  the radius of the circle.
   * @see         #penMode(int)
   * @see         #foreColor(java.awt.Color)
   */
  public static void paintCircle(int x, int y, int r) {
    Drawing.paintCircle(x, y, r);
  }
  public static void PaintCircle(int x, int y, int r) {
    Drawing.paintCircle(x, y, r);
  }

  /**
   * Inverts pixels inside the specified circle.
   * Every white pixel becomes black and reciprocally.
   * Pixels of other colors are changed in an unpredictable but reversible manner.
   * @param       x  the <em>x</em> coordinate of the circle.
   * @param       y  the <em>y</em> coordinate of the circle.
   * @param       r  the radius of the circle.
   */
  public static void invertCircle(int x, int y, int r) {
    Drawing.invertCircle(x, y, r);
  }
  public static void InvertCircle(int x, int y, int r) {
    Drawing.invertCircle(x, y, r);
  }

  /**
   * Draws an outline just inside the specified rounded-corner rectangle.
   * The pen location is not changed.
   * @param       r  a Rect object that specifies the rectangle to be framed.
   * @param       arcWidth  the horizontal diameter of curvature for the corner.
   * @param       arcHeight  the vertical diameter of curvature for the corner.
   * @see         Rect
   * @see         #penMode(int)
   * @see         #penSize(int, int)
   * @see         #foreColor(java.awt.Color)
   */
  public static void frameRoundRect(Rect r, int arcWidth, int arcHeight) {
    Drawing.frameRoundRect(r, arcWidth, arcHeight);
  }
  public static void FrameRoundRect(Rect r, int arcWidth, int arcHeight) {
    Drawing.frameRoundRect(r, arcWidth, arcHeight);
  }

  /**
   * Paints inside the specified rounded-corner rectangle.
   * @param       r  a Rect object that specifies the rectangle to be painted.
   * @param       arcWidth  the horizontal diameter of curvature for the corner.
   * @param       arcHeight  the vertical diameter of curvature for the corner.
   * @see         Rect
   * @see         #penMode(int)
   * @see         #foreColor(java.awt.Color)
   */
  public static void paintRoundRect(Rect r, int arcWidth, int arcHeight) {
    Drawing.paintRoundRect(r, arcWidth, arcHeight);
  }
  public static void PaintRoundRect(Rect r, int arcWidth, int arcHeight) {
    Drawing.paintRoundRect(r, arcWidth, arcHeight);
  }

  /**
   * Paints inside the specified rounded-corner rectangle, 
   * using the background color.
   * @param       r  a Rect object that specifies the rectangle to be erased.
   * @param       arcWidth  the horizontal diameter of curvature for the corner.
   * @param       arcHeight  the vertical diameter of curvature for the corner.
   * @see         Rect
   * @see         #backColor(java.awt.Color)
   */
  public static void eraseRoundRect(Rect r, int arcWidth, int arcHeight) {
    Drawing.eraseRoundRect(r, arcWidth, arcHeight);
  }
  public static void EraseRoundRect(Rect r, int arcWidth, int arcHeight) {
    Drawing.eraseRoundRect(r, arcWidth, arcHeight);
  }

  /**
   * Inverts pixels inside the specified rounded-corner rectangle.
   * Every white pixel becomes black and reciprocally.
   * Pixels of other colors are changed in an unpredictable but reversible manner.
   * @param       r  a Rect object that specifies the rectangle to be inverted.
   * @param       arcWidth  the horizontal diameter of curvature for the corner.
   * @param       arcHeight  the vertical diameter of curvature for the corner.
   * @see         Rect
   */
  public static void invertRoundRect(Rect r, int arcWidth, int arcHeight) {
    Drawing.invertRoundRect(r, arcWidth, arcHeight);
  }
  public static void InvertRoundRect(Rect r, int arcWidth, int arcHeight) {
    Drawing.invertRoundRect(r, arcWidth, arcHeight);
  }

  /**
   * Draws an arc of outline just inside the oval that fits inside the 
   * specified rectangle.
   * The startAngle parameter indicates where the arc begins and is 
   * treated mod 36Ø.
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
  public static void frameArc(Rect r, int startAngle, int arcAngle) {
	Drawing.frameArc(r, startAngle, arcAngle);
  }
  public static void FrameArc(Rect r, int startAngle, int arcAngle) {
	Drawing.frameArc(r, startAngle, arcAngle);
  }

  /**
   * Paints inside a wedge of the oval that fits inside the specified rectangle.
   * The startAngle parameter indicates where the arc begins and is 
   * treated mod 36Ø.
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
  public static void paintArc(Rect r, int startAngle, int arcAngle) {
    Drawing.paintArc(r, startAngle, arcAngle);
  }
  public static void PaintArc(Rect r, int startAngle, int arcAngle) {
    Drawing.paintArc(r, startAngle, arcAngle);
  }

  /**
   * Paints inside a wedge of the oval that fits inside the specified rectangle, 
   * using the background color.
   * The startAngle parameter indicates where the arc begins and is 
   * treated mod 36Ø.
   * The arcAngle parameters defines the extent of the arc.
   * The angles are given in degrees. A positive angle goes clockwise.
   * Zero degree is at l2 o'clock.
   * @param       r  a Rect object that specifies the wedge to be erased.
   * @param       startAngle  indicates where the arc begins.
   * @param       arcAngle  defines the extent of the arc.
   * @see         Rect
   * @see         #backColor(java.awt.Color)
   */
  public static void eraseArc(Rect r, int startAngle, int arcAngle) {
    Drawing.eraseArc(r, startAngle, arcAngle);
  }
  public static void EraseArc(Rect r, int startAngle, int arcAngle) {
    Drawing.eraseArc(r, startAngle, arcAngle);
  }

  /**
   * Inverts pixels inside a wedge of the oval that fits inside the specified rectangle.
   * Every white pixel becomes black and reciprocally.
   * Pixels of other colors are changed in an unpredictable but reversible manner.
   * The startAngle parameter indicates where the arc begins and is 
   * treated mod 36Ø.
   * The arcAngle parameters defines the extent of the arc.
   * The angles are given in degrees. A positive angle goes clockwise.
   * Zero degree is at l2 o'clock.
   * @param       r  a Rect object that specifies the wedge to be inverted.
   * @param       startAngle  indicates where the arc begins.
   * @param       arcAngle  defines the extent of the arc.
   * @see         Rect
   */
  public static void invertArc(Rect r, int startAngle, int arcAngle) {
    Drawing.invertArc(r, startAngle, arcAngle);
  }
  public static void InvertArc(Rect r, int startAngle, int arcAngle) {
    Drawing.invertArc(r, startAngle, arcAngle);
  }

  /**
   * Draws an outline of the specified polygon.
   * @param       points  an array of Point objects that specify the polygon to be framed.
   * @param       pCount  the number of useful points.
   * @see         Point
   * @see         #newPointArray(int)
   * @see         #penMode(int)
   * @see         #penSize(int, int)
   * @see         #foreColor(java.awt.Color)
   */
  public static void framePolygon(Point[] points, int pCount) {
    Drawing.framePolygon(points, pCount);
  }
  public static void FramePolygon(Point[] points, int pCount) {
    Drawing.framePolygon(points, pCount);
  }

  /**
   * Paints inside the specified polygon.
   * The area inside the polygon is defined using the even-odd fill rule.
   * @param       points  an array of Point objects that specify the polygon to be painted.
   * @param       pCount  the number of useful points.
   * @see         Point
   * @see         #newPointArray(int)
   * @see         #penMode(int)
   * @see         #foreColor(java.awt.Color)
   */
  public static void paintPolygon(Point[] points, int pCount) {
    Drawing.paintPolygon(points, pCount);
  }
  public static void PaintPolygon(Point[] points, int pCount) {
    Drawing.paintPolygon(points, pCount);
  }

  /**
   * Paints inside the specified polygon, using the background color.
   * The area inside the polygon is defined using the even-odd fill rule.
   * @param       points  an array of Point objects that specify the polygon to be erased.
   * @param       pCount  the number of useful points.
   * @see         Point
   * @see         #newPointArray(int)
   * @see         #backColor(java.awt.Color)
   */
  public static void erasePolygon(Point[] points, int pCount) {
    Drawing.erasePolygon(points, pCount);
  }
  public static void ErasePolygon(Point[] points, int pCount) {
    Drawing.erasePolygon(points, pCount);
  }

  /**
   * Inverts pixels inside the specified polygon.
   * The area inside the polygon is defined using the even-odd fill rule.
   * @param       points  an array of Point objects that specify the polygon to be erased.
   * @param       pCount  the number of useful points.
   * @see         Point
   * @see         #newPointArray(int)
   */
  public static void invertPolygon(Point[] points, int pCount) {
    Drawing.invertPolygon(points, pCount);
  }
  public static void InvertPolygon(Point[] points, int pCount) {
    Drawing.invertPolygon(points, pCount);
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
  public static int stringWidth(String s) {
    return Drawing.stringWidth(s);
  }
  public static int StringWidth(String s) {
    return Drawing.stringWidth(s);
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
  public static int textWidth(char textBuf[], int firstByte, int byteCount) {
	return Drawing.textWidth(textBuf, firstByte, byteCount);
  }
  public static int TextWidth(char textBuf[], int firstByte, int byteCount) {
	return Drawing.textWidth(textBuf, firstByte, byteCount);
  }
  
  /**
   * Returns the width in pixels of the specified character.
   * This value is added to the pen horizontal coordinate when the 
   * char is drawn.
   * @param       c  the character to be measured text begins.
   * @return      the width of the specified character.
   * @see         #drawChar(char)
   */
  public static int charWidth(char c) {
    return Drawing.charWidth(c);
  }
  public static int CharWidth(char c) {
    return Drawing.charWidth(c);
  }

  /**
   * Draws the given text string.
   * The string is placed beginning at the current pen location and extending right.
   * The pen location ends up to the right of the last character in the string.
   * @param       s  the string to be drawn.
   * @see         #moveTo(int, int)
   * @see         #foreColor(java.awt.Color)
   */
  public static void drawString(String s) {
    Drawing.drawString(s);
  }
  public static void DrawString(String s) {
    Drawing.drawString(s);
  }

  /**
   * Draws the specified text string.
   * The text is placed beginning at the current pen location and extending right.
   * The pen location ends up to the right of the last character in the text.
   * @param       textBuf  the array of characters that stores the text.
   * @param       firstByte  indicates where the drawn text begins.
   * @param       byteCount  indicates the number of characters to be drawn.
   * @see         #moveTo(int, int)
   * @see         #foreColor(java.awt.Color)
   */
  public static void drawText(char textBuf[], int firstByte, int byteCount) {
	Drawing.drawText(textBuf, firstByte, byteCount);
  }
  public static void DrawText(char textBuf[], int firstByte, int byteCount) {
	Drawing.drawText(textBuf, firstByte, byteCount);
  }
  
  /**
   * Draws the specified character.
   * The character is placed beginning at the current pen location and extending right.
   * The pen location ends up to the right of the character.
   * @param       c  the character to be measured text begins.
   * @param       textBuf  the array of characters that stores the text.
   * @param       firstByte  indicates where the drawn text begins.
   * @param       byteCount  indicates the number of characters to be drawn.
   * @see         #moveTo(int, int)
   * @see         #foreColor(java.awt.Color)
   */
  public static void drawChar(char c) {
    Drawing.drawChar(c);
  }
  public static void DrawChar(char c) {
    Drawing.drawChar(c);
  }

// Divers
  
  /**
   * Returns the current number of ticks (sixtieths of a second) 
   * since midnight, January 1, 1970 UTC.
   * @return      the number of ticks.
   */
  public static long tickCount() {
	return System.currentTimeMillis()*60/1000;
  }
  public static long TickCount() {
	return tickCount();
  }
  
  /**
   * Causes the system to beep
   * @param       duration  actually without any effect.
   */
  public static void sysBeep(int duration) {
	Toolkit.getDefaultToolkit().beep();
  }
  public static void SysBeep(int duration) {
	sysBeep(duration);
  }

  /**
   * Returns the short int value corresponding to the 16 most significant 
   * bits of the given 32 bits integer.
   * @param       value  the given 32 bits integer.
   * @return      the 16 most significant bits, as a short value.
   * @see         #loWord(int)
   */
  public static short hiWord(int value) {
    return (short)((value>>16) & 0xFFFF);
  }
  public static short HiWord(int value) {
    return hiWord(value);
  }

  /**
   * Returns the short int value corresponding to the 16 least significant 
   * bits of the given 32 bits integer.
   * @param       value  the given 32 bits integer.
   * @return      the 16 least significant bits, as a short value.
   * @see         #hiWord(int)
   */
  public static short loWord(int value) {
    return (short)(value & 0xFFFF);
  }
  public static short LoWord(int value) {
    return loWord(value);
  }

  /**
   * Returns a pseudo-random, uniformly distributed, integer value 
   * in the range from -32768 through 32767.
   * The returned value depends on the global variable randSeed.
   * @return      a pseudo-random short value.
   * @see         #randSeed
   */
  public static short random() {
    int hiRand, loRand;

    hiRand = 16807 * ((randSeed >> 16) & 0xFFFF);
    loRand = 16807 * (randSeed & 0xFFFF);
    randSeed = (hiRand << 16) + 2 * ((hiRand >> 16) & 0xFFFF);
    if ( randSeed < 0 )
      randSeed = (randSeed & 0x7FFFFFFF) + 1;
    if ( randSeed >= 0x7FFFFFFF - loRand )
      randSeed -= 0x7FFFFFFF;
    randSeed += loRand;
    return (short)(randSeed & 0xFFFF);
  }
  public static short Random() {
    return random();
  }

}  // end class MacLib

/**
 * This class implements a concurrent thread running an events dispatcher in order to 
 * improve the responsiveness of the DrawingFrame.
 * Inspired from EventDispatchThread, a private class of java.awt.
 * @version  24 apr 1998
 * @author   Philippe Chassignet, Ecole Polytechnique
 * @see      DrawingFrame
 * @see      MacLib
 * @see      EventDispatchThread
 */
class Dispatcher extends Thread {
  private EventQueue theQueue;

  Dispatcher() {
    super("AWT-MacLib-Dispatcher");
    theQueue = Toolkit.getDefaultToolkit().getSystemEventQueue();
  }

  public void run() {
    while ( true ) {
      try {
        AWTEvent event = theQueue.getNextEvent();
        Object src = event.getSource();
        if ( src instanceof Component )
          ((Component)src).dispatchEvent(event);
        else if ( src instanceof MenuComponent )
          ((MenuComponent)src).dispatchEvent(event);
        else if ( event instanceof ActiveEvent )
			// This could become the sole method of dispatching in time, and 
			// moved to the event queue's dispatchEvent() method.
		  ((ActiveEvent)event).dispatch();
      } catch( ThreadDeath death ) {
        return;
      } catch( Throwable e ) {
        System.err.println("Exception occurred during event dispatching:");
        e.printStackTrace();
      }
    }
  }

}  // end class Dispatcher
