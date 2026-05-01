

/************************************************}
{                                                }
{   JDK 1.1                                      }
{   Extensions graphiques compatibles QuickDraw  }
{   P.Chassignet, Ecole Polytechnique, 1998      }
{                                                }
{   dernie`re mise a` jour: 10/11/98             }
{                                                }
{************************************************/

import java.awt.*;
import java.awt.event.*;

/**
 * A DrawingFrame is a graphic top-level window associated with an 
 * off-screen image for backing store.
 * The drawings are done on the off-screen image, using a graphic context 
 * obtained by a call to the <code>getGraf</code> method.
 * The drawings are shown from the off-screen image by invoking the 
 * <code>doExpose</code> method.
 * A DrawingFrame also implements listeners for receiving keyboard and 
 * mouse events.
 * @version  10 nov 1998
 * @author   Philippe Chassignet, Ecole Polytechnique
 * @see      MacLib
 */
public final class DrawingFrame extends Frame 
  implements WindowListener, MouseListener, MouseMotionListener, KeyListener {

  public static final int NONE = 0;
  public static final int SHIFT = Event.SHIFT_MASK;
  public static final int CONTROL = Event.CTRL_MASK;
  public static final int META = Event.META_MASK;
  
  private static int ScreenH = 720, ScreenW = 576;

  private Insets insets;
  private Image pixmap;
  private java.awt.Point mouseLocation;
  private Object mouseState;
  private Object charLock;
  private boolean buttonDown;
  private int buttonState;
  private char lastChar;

  /**
   * Constructs and initializes a DrawingFrame with the specified title.
   * @param       title the title for the DrawingFrame
   */
  public DrawingFrame(String title) {
    super(title);
    setVisible(true);
    setBounds(400, 40, 200, 200);
    setBackground(Color.white);
    setCursor(Cursor.getPredefinedCursor(Cursor.CROSSHAIR_CURSOR));
    insets = getInsets();
    pixmap = createImage(ScreenW, ScreenH);
    mouseLocation = new java.awt.Point();
    mouseState = new Object();
    charLock = new Object();
    buttonDown = false;
    buttonState = NONE;
    lastChar = 0;
    addWindowListener(this);
    addMouseListener(this);
    addMouseMotionListener(this);
    addKeyListener(this);
  }

  /**
   * Constructs and initializes a DrawingFrame named "Drawing".
   */
  public DrawingFrame() {
    this("Drawing");
  }

  /**
   * Disposes of this DrawingFrame.
   * This method must be called to release the resources.
   */
  public synchronized void dispose() {
    System.err.println("dispose DrawingFrame\n") ;
    setVisible(false);
    charLock = null;
    mouseState = null;
    mouseLocation = null;
    pixmap.flush();
    pixmap = null;
    insets = null;
    removeKeyListener(this);
    removeMouseMotionListener(this);
    removeMouseListener(this);
    removeWindowListener(this);
    super.dispose();
  }
 
  /**
   * Called by the garbage collector when there are no more reference to 
   * this DrawingFrame.
   */
  public void finalize() throws Throwable{
    dispose();
  }

  /**
   * Resets this DrawingFrame.
   */
  public synchronized void reset() {
    lastChar = 0;
    clear();
  }

  /**
   * Returns a graphic context in order to draw onto the off-screen image 
   * associated to this DrawingFrame.
   * This context should be explicitely disposed when finished.
   * @return      the Graphics object.
   * @see         Graphics#dispose()
   */
  public Graphics getGraf() {
    return pixmap.getGraphics();
  }

  /**
   * Gets the drawing bounds of this DrawingFrame.
   * @return      a new Rectangle object filled with the screen coordinates.
   */
  public Rectangle getPortBounds() {
    Rectangle b = getBounds();
    return new Rectangle(b.x + insets.left, b.y + insets.top, 
                         b.width - insets.left - insets.right, 
                         b.height - insets.top - insets.bottom);
  }

  /**
   * Sets the drawing bounds of this DrawingFrame as specified by the 
   * given Rectangle object.
   * @param       a Rectangle object that specifies the screen coordinates.
   */
  public void setPortBounds(Rectangle r) {
    setBounds(r.x - insets.left, r.y - insets.top, 
              r.width + insets.left + insets.right, 
              r.height + insets.bottom + insets.top);
    validate();
  }

  /**
   * Paints the specified rectangular area of this DrawingFrame with the 
   * content of the associated off-screen image.
   * @param       left  the <em>left</em> coordinate of the filled area.
   * @param       top  the <em>top</em> coordinate of the filled area.
   * @param       right  the <em>right</em> coordinate of the filled area.
   * @param       bottom  the <em>bottom</em> coordinate of the filled area.
   */
  public void doExpose(int left, int top, int right, int bottom) {
    Graphics g = getGraphics();
    getGraphics().drawImage(pixmap, left+insets.left, top+insets.top, 
                                    right+insets.left, bottom+insets.top, 
                                    left, top, right, bottom, null);
    g.dispose();
  }

  /**
   * Invoked by the event handler when the window needs to be repaint.
   * Results in copying the content of the associated off-screen image. 
   */
  public void paint(Graphics g) {
    if ( pixmap != null )
      g.drawImage(pixmap, insets.left, insets.top, null);
  }

  /**
   * Refreshs the window content from the associated off-screen image.
   */
  private void refresh() {
    Graphics g = getGraphics();
    paint(g);
    g.dispose();
  }

  /**
   * Clears the associated off-screen image and updates the window.
   */
  private void clear() {
    Graphics g = pixmap.getGraphics();
    g.clearRect(0, 0, ScreenW, ScreenH);
    g.dispose();
    refresh();
  }

// WindowListener

  /**
   * Invoked by the event handler when the window has been opened.
   */
  public void windowOpened(WindowEvent e) {
  } 

  /**
   * Invoked by the event handler when the window is in the process of 
   * being closed.
   * The close operation is overridden at this point.
   */
  public synchronized void windowClosing(WindowEvent e) {
    System.err.println("windowClosing\n") ;
    setVisible(false);
  }

  /**
   * Invoked by the event handler when the window has been closed.
   */
  public void windowClosed(WindowEvent e) {
    System.err.println("windowClosed\n") ;
  }

  /**
   * Invoked by the event handler when the window is iconified.
   */
  public void windowIconified(WindowEvent e) {
    System.err.println("windowIconified\n") ;
  }

  /**
   * Invoked by the event handler when the window is de-iconified.
   */
  public void windowDeiconified(WindowEvent e) {
    System.err.println("windowDeiconified\n") ;
  }

  /**
   * Invoked by the event handler when the window is activated.
   */
  public void windowActivated(WindowEvent e) {
  }

  /**
   * Invoked by the event handler when the window is de-activated.
   */
  public void windowDeactivated(WindowEvent e) {
  }

// MouseListener

  private void getMouseLocation(MouseEvent e) {
    mouseLocation.x = e.getX()-insets.left;
    mouseLocation.y = e.getY()-insets.top;
  }

  /**
   * Invoked by the event handler when the mouse has been clicked 
   * on the window.
   */
  public void mouseClicked(MouseEvent e) {
  }

  /**
   * Invoked by the event handler when a mouse button has been pressed 
   * on the window.
   */
  public void mousePressed(MouseEvent e) {
    buttonDown = true;
    synchronized(mouseLocation) {
      getMouseLocation(e);
    }
    synchronized(mouseState) {
      buttonState = NONE;
      if ( e.isShiftDown() )
        buttonState |= SHIFT;
      if ( e.isControlDown() )
        buttonState |= CONTROL;
      if ( e.isAltDown() )
        buttonState |= META;
      mouseState.notify();
    }
  }

  /**
   * Invoked by the event handler when a mouse button has been released 
   * on the window.
   */
  public void mouseReleased(MouseEvent e) {
    buttonDown = false;
    synchronized(mouseLocation) {
      getMouseLocation(e);
      mouseLocation.notify();
    }
    synchronized(mouseState) {
      mouseState.notify();
    }
  }

// MouseMotionListener

  /**
   * Invoked by the event handler when the mouse enters the window.
   */
  public void mouseEntered(MouseEvent e) {
    synchronized(mouseLocation) {
      getMouseLocation(e);
    }
  }

  /**
   * Invoked by the event handler when the mouse exits the window.
   */
  public void mouseExited(MouseEvent e) {
  }

  /**
   * Invoked by the event handler when a mouse button is pressed  
   * on the window and then dragged.
   * Mouse drag events will continue to be delivered to the window until 
   * the mouse button is released (regardless of whether the mouse position 
   * is within the bounds of the window).
   */
  public void mouseDragged(MouseEvent e) {
    synchronized(mouseLocation) {
      getMouseLocation(e);
      mouseLocation.notify();
    }
  }

  /**
   * Invoked by the event handler when the mouse has been moved 
   * on the window (with no button down).
   */
  public void mouseMoved(MouseEvent e) {
    synchronized(mouseLocation) {
      getMouseLocation(e);
    }
  }

// Mouse user interface

  /**
   * Returns the state of the mouse button associated to this DrawingFrame.
   * @return      <code>true</code> if the button is currently down;
   *              <code>false</code> otherwise.
   */
  public boolean getButton() {
    return buttonDown;
  }

  /**
   * Returns the current mouse location (relative to this DrawingFrame) 
   * as a <code>java.awt.Point</code>.
   * @return      the java.awt.Point object.
   */
  public java.awt.Point getMouse() {
    synchronized(mouseLocation) {
      return mouseLocation;
    }
  }

  /**
   * Waits until the mouse button is pressed or released.
   * Returns the state of the mouse button associated to this DrawingFrame.
   * @return      <code>true</code> if the button is currently down;
   *              <code>false</code> otherwise.
   */
  public boolean waitClick() {
    synchronized(mouseState) {
      try {
        mouseState.wait();
      }
      catch( InterruptedException it ) {}
    }
    return buttonDown;
  }

  /**
   * Waits until the mouse button is released, after being pressed, or until 
   * the mouse location is dragged.
   * Returns the issued mouse location (relative to this DrawingFrame) 
   * as a <code>java.awt.Point</code>.
   * @return      the java.awt.Point object.
   */
  public java.awt.Point waitMouse() {
    synchronized(mouseLocation) {
      try {
        mouseLocation.wait();
      }
      catch( InterruptedException it ) {}
      return mouseLocation;
    }
  }

  /**
   * Returns the int value that describes the modifier keys state at the 
   * time of the last mouse pressed event.
   * The returned value is either <code>NONE</code>, or a combination of 
   * the <code>SHIFT</code>, <code>CONTROL</code> and <code>META</code> 
   * (for the <em>Alt</em> key) constant flags.
   * @return      the modifier keys state as an int value.
   */
  public int getButtonState() {
    synchronized(mouseState) {
      return buttonState;
    }
  }

// KeyListener

  /**
   * Invoked by the event handler when a key has been typed.
   * This event occurs when a key press is followed by a key release.
   */
  public void keyTyped(KeyEvent e) {
  }

  /**
   * Invoked by the event handler when a key has been pressed.
   */
  public synchronized void keyPressed(KeyEvent e) {
    synchronized(charLock) {
      lastChar = e.getKeyChar();
      charLock.notify();
    }
  }

  /**
   * Invoked by the event handler when a key has been released.
   */
  public void keyReleased(KeyEvent e) {
  }


// Keyboard user interface

  /**
   * Returns the char corresponding to the last keyboard event, if any occurs 
   * and the char is still kept available.
   * This char remains available for further calls.
   * @return      the char, if any, <code>0</code> otherwise.
   * @see         #getKey()
   */
  public char peekKey() {
    return lastChar;
  }

  /**
   * Returns the char corresponding to the last keyboard event.
   * If no char is available, will block until a new keyboard event occurs.
   * The char is made unavailable for further calls.
   * @return      the char.
   * @see         #peekKey()
   */
  public char getKey() {
    char last;

    synchronized(charLock) {
      if( lastChar == 0 )
        try {
          charLock.wait();
        }
        catch( InterruptedException it ) {}
      last = lastChar;
      lastChar = 0;
    }
    return last;
  }
  
  /**
   * Returns a string representation of the state of this DrawingFrame.
   * Invoked by the inherited method <code>toString()</code>.
   * @return      the string representation of internal parameters.
   */
  protected String paramString() {
	String str = super.paramString();
	str += ",pixmap=" + pixmap.toString();
	str += ",button=" + buttonDown;
	str += ",mouse=[" + mouseLocation.x + "," + mouseLocation.y + "]";
	str += ",key=['" + lastChar + "'(0x" + Integer.toString(lastChar, 16) + ")]";
    return str;
  }

}  // end class DrawingFrame
