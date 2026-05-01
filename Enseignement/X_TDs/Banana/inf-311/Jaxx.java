

// $Build: jcc Jaxx.java TD.java$
// F.Bourdoncle et P.Chassignet

import java.io.*;
import java.awt.*;
import java.awt.event.*;
import java.lang.*;
import java.lang.reflect.*;
import sun.tools.javac.*;
import java.util.*;

class Console extends OutputStream {
  ByteArrayOutputStream content;
  TextArea area;
  public PrintWriter writer;
  
  public Console(TextArea a) {
    content = new ByteArrayOutputStream();
    area = a;
    writer = new PrintWriter(this, true);
  }
  
  public void reset() {
    content.reset();
    area.setText("");
  }
  
  public void write(byte b[], int off, int len) throws IOException {
    content.write(b, off, len);
  }
  
  public void write(byte b[]) throws IOException {
    content.write(b, 0, b.length);
  }
  
  public void write(int b) throws IOException {
    content.write(b);
  }
  
  public void flush() {
    area.append(content.toString());
    content.reset();
  }
  
  public void close() throws IOException {
    flush();
  }

  public void print(String s) {
    writer.print(s);
    writer.flush();
  }
  
  public void println(String s) {
    writer.println(s);
    writer.flush();
  }
}

/**
 * Java editor.
 **/
class Editor extends TextArea implements KeyListener, TextListener {
  private String clipboard = "";
  private String text = null;
  private boolean changed = false;
  private boolean newText = true;
  
  Editor() {
    super("", 24, 80, TextArea.SCROLLBARS_VERTICAL_ONLY);
    addTextListener(this);
    addKeyListener(this);
  }

  public void setChanged(boolean b) {
    changed = b;
  }
  
  public boolean getChanged() {
    return changed;
  }
  
  public void keyTyped(KeyEvent e) {
    // Consume events handled in "keyPressed"
    switch (e.getKeyChar()) {
    case '\n':
    case '\r':
    case '\t':
    case '}':
      e.consume();
      break;
      
    default:
      break;
    }
  }
  
  public void keyPressed(KeyEvent e) {
    if (e.isControlDown() && !e.isAltDown()) {
      // Control keys
      switch (e.getKeyCode()) {
      case KeyEvent.VK_W:
        e.consume();
        cut();
        break;

      case KeyEvent.VK_Y:
        e.consume();
        paste();
        break;

      default:
        break;
      }
    } else if (e.isAltDown() && !e.isControlDown()) {
      // Meta keys
      switch (e.getKeyCode()) {
      case KeyEvent.VK_W:
        e.consume();
        copy();
        break;

      default:
        break;
      }
    } else {
      // Regular characters
      switch (e.getKeyChar()) {
      case '\n':
      case '\r':
        int caret = getCaretPosition();
        e.consume();
        insert("\n", caret);
        text = null;
        setCaretPosition(caret + 1);
        indentLine();
        break;

      case '}':
        e.consume();
        closingBrace();
        break;

      case '\t':
        e.consume();
        indentLine();
        break;

      default:
        break;
      }
    }
  }
  
  public void keyReleased(KeyEvent e) {
    // Consume events handled in "keyPressed"
    switch (e.getKeyChar()) {
    case '\n':
    case '\r':
    case '\t':
    case '}':
      e.consume();
      break;
      
    default:
      break;
    }
  }

  public synchronized void textValueChanged(TextEvent e) {
    if (!newText) {
      changed = true;
    }
    text = null;
    newText = false;
  }

  public synchronized String getText() {
    if (text == null) {
      text = super.getText();
    }
    return text;
  }

  public synchronized void setText(String s) {
    text = null;
    newText = true;
    changed = false;
    super.setText(s);
  }

  public synchronized int bol(int n) {
    String t = getText();

    while (n > 0 && t.charAt(n - 1) != '\n') {
      --n;
    }

    return n;
  }
  
  public synchronized int eol(int n) {
    String t = getText();
    int len = t.length();

    while (n < len && t.charAt(n) != '\n') {
      ++n;
    }

    return n;
  }

  public synchronized void indentLine() {
    int caret = getCaretPosition();
    String t = getText();
    int len = t.length();
    int bol2 = bol(caret);
    int needed = 0;
    
    // Count the number of spaces to add
    if (bol2 > 0) {
      // Number of leading spaces on the line above
      int bol1 = bol(bol2 - 1);
      while (bol1 < bol2 && t.charAt(bol1++) == ' ') {
        ++needed;
      }

      // Extra indentation for opening braces
      if (bol2 > 1 && t.charAt(bol2 - 2) == '{') {
        needed += 2;
      }
    }

    // Count the current number of spaces
    int actual = 0;
    int i = bol2;
    while (i < len && t.charAt(i) == ' ') {
      ++i;
      ++actual;
    }

    // Correction for closing braces
    if (i < len && t.charAt(i) == '}') {
      needed -= 2;
    }

    // Final check
    if (needed < 0) {
      needed = 0;
    }
    
    // Insert or delete the rigth number of spaces
    if (actual > needed) {
      replaceRange("", bol2, bol2 + (actual - needed));
      text = null;
    } else {
      StringBuffer b = new StringBuffer();
      for (int j = 0 ; j < (needed - actual) ; ++j) {
        b.append(' ');
      }
      insert(b.toString(), bol2);
      text = null;
    }

    // Set the caret
    if (caret + (needed - actual) < bol2 + needed) {
      setCaretPosition(bol2 + needed);
    } else {
      setCaretPosition(caret + (needed - actual));
    }
  }
  
  public synchronized void closingBrace() {
    int caret = getCaretPosition();
    String t = getText();
    if (caret > 1 &&
        t.charAt(caret - 1) == ' ' &&
        t.charAt(caret - 2) == ' ') {
      replaceRange("}", caret - 2, caret);
      text = null;
    } else {
      insert("}", caret);
      text = null;
    }
  }
  
  public synchronized void copy() {
    clipboard = getSelectedText();
  }
  
  public synchronized void cut() {
    clipboard = getSelectedText();
    replaceRange("", getSelectionStart(), getSelectionEnd());
    text = null;
  }
  
  public synchronized void paste() {
    insert(clipboard, getCaretPosition());
    text = null;
  }
  
  public synchronized void beginningOfLine() {
    setCaretPosition(bol(getCaretPosition()));
  }
  
  public synchronized void endOfLine() {
    setCaretPosition(eol(getCaretPosition()));
  }
  
  public synchronized void insertLine() {
    int caret = getCaretPosition();
    insert("\n", caret);
    text = null;
    setCaretPosition(caret);
  }
  
  public synchronized void deleteChar() {
    String t = getText();
    int len = t.length();
    int caret = getCaretPosition();

    if (caret < len) {
      replaceRange("", caret, caret + 1);
      text = null;
    }
  }
  
  public synchronized void killLine() {
    String t = getText();
    int len = t.length();
    int beg = getCaretPosition();
    int end = eol(beg);
    if (beg == end && end < len && t.charAt(end) == '\n') {
      ++end;
    }
    if (beg < end) {
      clipboard = t.substring(beg, end);
      replaceRange("", beg, end);
      text = null;
    }
  }
}

class Loader extends ClassLoader {
  private Hashtable classes = new Hashtable();
  String directory = null;
  
  public Loader(String directory) {
    this.directory = directory;
  }

  private byte getClassImplFromDataBase(String className)[] {
    byte result[];
    
    try {
      File classFile= new File(new File(directory, "classes"),
			       className + ".class");
      FileInputStream fi = new FileInputStream(classFile);
      int available = fi.available();
      result = new byte[available];
      if (fi.read(result) == available) {
	return result;
      } else {
	return null;
      }
    } catch (Exception e) {

      /*
       * If we caught an exception, either the class wasnt found or it
       * was unreadable by our process.
       */
      return null;
    }
  }

  /**
   * This is a simple version for external clients since they
   * will always want the class resolved before it is returned
   * to them.
   */
  public Class loadClass(String className) throws ClassNotFoundException {
    return loadClass(className, true);
  }

  /**
   * This is the required version of loadClass which is called
   * both from loadClass above and from the internal function
   * FindClassFromClass.
   */
  public synchronized Class loadClass(String className, boolean resolveIt)
    throws ClassNotFoundException {
    Class result;
    byte  classData[];

    // Check our local cache of classes
    result = (Class) classes.get(className);
    if (result != null) {
       return result;
    }
    
    // Check with the primordial class loader
    try {
      result = super.findSystemClass(className);
      return result;
    } catch (ClassNotFoundException e) {
    }

    // Try to load it from our repository
    classData = getClassImplFromDataBase(className);
    if (classData == null) {
      throw new ClassNotFoundException();
    }

    // Define it (parse the class file)
    result = defineClass(className, classData, 0, classData.length);
    if (result == null) {
      throw new ClassFormatError();
    }

    if (resolveIt) {
      resolveClass(result);
    }

    classes.put(className, result);
    return result;
  }
}

class Runner extends Thread {
  Method entryMethod;
  PrintWriter consoleWriter;
  
  Runner(Method m, PrintWriter w) {
    super("Jaxx Runner");
    entryMethod = m;
    consoleWriter = w;
    this.setPriority(4);
  }

  public void run() {
    try {
      TD.initTD();
      entryMethod.invoke(null, new Object[] {new String[0]});
      consoleWriter.println("Program terminated.");
    }
    catch (InvocationTargetException e) {
      consoleWriter.println("Error in program:");
      e.getTargetException().printStackTrace(consoleWriter);
      consoleWriter.println("Program aborted.");
    }
    catch (IllegalAccessException e) {
      consoleWriter.println("Error: " + e);
    }
  }

}

/**
 * Integrated development environment.
 **/
public abstract class Jaxx {
  // Constants
  static final String javaExtension = ".java";
  static final Label findStatus = new Label("                               ");
  static final Font guiFont = new Font("SansSerif", Font.BOLD, 12);
  static final Font textFont = new Font("SansSerif", Font.BOLD, 12);
  static final Menu fileMenu = new Menu("File");
  static final TextField findField = new TextField();
  static final MenuItem openMenuItem =
    new MenuItem("Open...");
  static final MenuItem saveMenuItem =
    new MenuItem("Save", new MenuShortcut('s'));
  static final MenuItem closeMenuItem =
    new MenuItem("Close", new MenuShortcut('s'));
  static final MenuItem quitMenuItem =
    new MenuItem("Quit");
  static final MenuItem cutMenuItem =
    new MenuItem("Cut", new MenuShortcut('x'));
  static final MenuItem copyMenuItem =
    new MenuItem("Copy", new MenuShortcut('c'));
  static final MenuItem pasteMenuItem =
    new MenuItem("Paste", new MenuShortcut('v'));
  static final MenuItem bolMenuItem =
    new MenuItem("Beginning of line", new MenuShortcut('a'));
  static final MenuItem eolMenuItem =
    new MenuItem("End of line", new MenuShortcut('e'));
  static final MenuItem insertMenuItem =
    new MenuItem("Insert line", new MenuShortcut('o'));
  static final MenuItem deleteMenuItem =
    new MenuItem("Delete character", new MenuShortcut('d'));
  static final MenuItem killMenuItem =
    new MenuItem("Kill line", new MenuShortcut('k'));
  static final MenuItem findMenuItem =
    new MenuItem("Find...", new MenuShortcut('f'));
  static final MenuItem runMenuItem =
    new MenuItem("Run", new MenuShortcut('r'));
  static final MenuItem stopMenuItem =
    new MenuItem("Interrupt", new MenuShortcut('i'));
  static final MenuItem nextErrorMenuItem =
    new MenuItem("Next error", new MenuShortcut('n'));
  static final Editor source = new Editor();
  static final TextArea messages =
    new TextArea("", 4, 80, TextArea.SCROLLBARS_VERTICAL_ONLY);
  static final Console console = new Console(messages);
  static final Vector classNames = new Vector();
  static final Vector classItems = new Vector();
  static final Color backgroundColor = new Color(230, 216, 174);
  static Thread compilationThread = null;
  static Runner runThread = null;
  static boolean runExec;
  
  // Class variables
  static Frame sourceFrame = new Frame();
  static Frame openFrame;
  static Frame findFrame;
  static Dialog saveDialog;
  static Label saveLabel;
  static String currentClass = null;
  static int error = 0;
  static String projectDirectory = null;
  static String projectName = null;
  static Process process = null;
  
  private static int bol(String s, int n) {
    int p = s.lastIndexOf("\n", n);
    int q = s.lastIndexOf("\r", n);
    if (p == -1) {
      return (q == -1) ? 0 : q + 1;
    } else if (q == -1) {
      return (p == -1) ? 0 : p + 1;
    } else {
      return (p < q) ? (q + 1) : (p + 1);
    }
  }

  private static void nextError() {
    String text = messages.getText();
    int len = text.length();
    int n = error + 1;

    if ((n = text.indexOf(".java:", n)) != -1) {
      // Get the file
      int bol = n;
      while (bol > 0) {
        char c = text.charAt(bol);
        if (c == '\n' || c == '\r' || c == '\\' || c == '/') {
          ++bol;
          break;
        } else {
          --bol;
        }
      }
      String file = text.substring(bol, n);

      // Get the line number
      int p = n + 6;
      int line = 0;
      while (line < len) {
        char c = text.charAt(p);
        if (Character.isDigit(c)) {
          line = 10 * line + (c - '0');
          ++p;
        } else {
          break;
        }
      }
      error = n;
      messages.setCaretPosition(n);
      open(true, false, file, line);
    }
  }
  
  private static void openProject() {
    // Open a file selection dialog
    final Frame projectFrame = new Frame("Project");
    projectFrame.setFont(guiFont);
    projectFrame.setBackground(backgroundColor);
    final FileDialog dialog = new FileDialog(projectFrame, "Project");
    dialog.setFont(guiFont);
    dialog.setFile("Program" + javaExtension);
    dialog.setFilenameFilter(new FilenameFilter () {
      public boolean accept(File dir, String name) {
	return name.endsWith(javaExtension);
      }
    });

    // Wait until a valid java source file name is given
    String name;
    boolean wrong;
    do {
      dialog.show();
      name = dialog.getFile();
      wrong = false;
      if (name == null) {
	System.exit(0);
      } else {
	name = name.trim();
        int len = name.length();
        if (len == 0 || !Character.isJavaIdentifierStart(name.charAt(0))) {
          wrong = true;
          continue;
        }
        int i;
        for (i = 0 ; i < name.length() ; ++i) {
          char c = name.charAt(i);
          if (c == '.') {
            break;
          }
          if (!Character.isJavaIdentifierPart(c)) {
            wrong = true;
            continue;
          }
        }
        if (i == name.length() || !name.substring(i).equals(javaExtension)) {
          wrong = true;
          continue;
        }
      }
    } while (wrong);

    // Project name and directory
    projectName = name.substring(0, name.length() - javaExtension.length());
    projectDirectory = dialog.getDirectory();
    
    // Get rid of the dialog
    dialog.setVisible(false);
    projectFrame.setVisible(false);
  }
  
  private static boolean compile(Console console) {
    // Create the "classes" subdirectory if needed
    File classesDir = new File(projectDirectory, "classes");
    if (!classesDir.isDirectory() &&
	!classesDir.mkdir()) {
      System.err.println("Cannot create the `classes' directory");
      return false;
    }

    // Delete all the classes in this directory
    String[] classes = classesDir.list(new FilenameFilter() {
      public boolean accept(File dir, String name) {
        return name.endsWith(".class");
      }
    });
    for (int i = 0 ; i < classes.length ; ++i) {
      File c = new File(classesDir, classes[i]);
      c.delete();
    }

    // Buil dteh array of arguments to "javac"
    Vector v = new Vector();
    v.addElement("-d");
    v.addElement(classesDir.toString());
    for (int i = 0 ; i < classNames.size() ; ++i) {
      String name = (String) classNames.elementAt(i);
      File file = new File(projectDirectory, name + javaExtension);
      v.addElement(file.toString());
    }
    String[] args = new String[v.size()];
    v.copyInto(args);
    
    // Compile the open files
    Main compiler = new Main(console, "javac");
    return compiler.compile(args);
  }

  private static void setClass(final String name) {
    // Set the title of the window
    sourceFrame.setTitle(name + " - Jaxx");
    
    // Set the current class
    currentClass = name;

    // Enable/disable the close menu
    closeMenuItem.setEnabled(!currentClass.equals(projectName));
    
    // Deselect all the items
    for (int i = 0 ; i < classItems.size() ; ++i) {
      CheckboxMenuItem item = (CheckboxMenuItem) classItems.elementAt(i);
      item.setState(false);
    }

    // Select the proper item
    for (int i = 0 ; i < classNames.size() ; ++i) {
      String n = (String) classNames.elementAt(i);
      if (n.equals(name)) {
        CheckboxMenuItem item = (CheckboxMenuItem) classItems.elementAt(i);
        item.setState(true);
        return;
      }
    }

    // Add a new item
    CheckboxMenuItem item = new CheckboxMenuItem(name, true);
    classNames.addElement(name);
    classItems.addElement(item);
    item.addItemListener(new ItemListener() {
      public void itemStateChanged(ItemEvent e) {
	open(true, false, name, -1);
      }
    });
    item.setFont(guiFont);
    fileMenu.insert(item, fileMenu.getItemCount() - 2);
  }
  
  private static void close() {
    for (int i = 0 ; i < classNames.size() ; ++i) {
      String n = (String) classNames.elementAt(i);
      if (n.equals(currentClass)) {
        CheckboxMenuItem item = (CheckboxMenuItem) classItems.elementAt(i);
        fileMenu.remove(item);
        classItems.removeElementAt(i);
        classNames.removeElementAt(i);
        open(true, false, projectName, -1);
        return;
      }
    }
  }
  
  private static void open(boolean exists, boolean project,
                           String name, int line) {
    boolean created = false;
    
    if (currentClass == null || !name.equals(currentClass)) {
      int i;
      int n;
      String src;

      // Save the old class
      if (currentClass != null) {
	saveDialog();
      }
      
      // Read the new file
      File f = new File(projectDirectory, name + javaExtension);
      try {
	FileInputStream fis = new FileInputStream(f);
	byte[] buffer = new byte[fis.available()];
	ByteArrayOutputStream content = new ByteArrayOutputStream();
	if ((n = fis.read(buffer)) > 0) {
	  content.write(buffer, 0, n);
	}
	fis.close();
	src = content.toString();
      } catch (IOException e) {
        if (exists) {
          console.println("Cannot load file \"" + f.getName() +
                         "\" (" + e.toString() + ").");
          return;
        } else if (project) {
          created = true;
          src = ("public class " + name + " extends TD {\n  " +
                 "public static void main(String[] args) {\n    \n  }\n}");
        } else {
          created = true;
          src = ("public class " + name + " extends TD {\n  " +
                 "" + name +"() {\n    \n  }\n}");
        }
      }

      // Update the text area
      source.setText(src);
      source.setChanged(created && !name.equals(projectName));
                        
      // Update the menu
      setClass(name);
    }

    if (line >= 0) {
      // Highlight the line
      String text = source.getText();
      int len = text.length();
      int i = 0;
      int beg = 0;
      
      for (i = 0 ; i < len && line > 0 ; ++i) {
        if (text.charAt(i) == '\n' || text.charAt(i) == '\r') {
          if (--line == 0) {
            source.select(beg, i);
            return;
          } else {
            beg = i + 1;
          }
        }
      }
      source.select(beg, len);
    }
  }

  private static void exit() {
    // Kill the child process if any
    synchronized (compilationThread) {
      if (process != null) {
        process.destroy();
      }
      System.exit(0);
    }
  }
  
  private static void saveDialog() {
    // Do nothing if the source didn't change
    if (!source.getChanged()) {
      return;
    }
    
    // Confirmation dialog
    saveLabel.setText("Save file \"" + projectName + javaExtension + "\" ?");
    saveDialog.show();
  }
    
  private static boolean save() {
    // Write the file
    try {
      File f = new File(projectDirectory, currentClass + javaExtension);
      FileWriter file = new FileWriter(f);
      file.write(source.getText());
      file.close();
    } catch (IOException e) {
      console.println("Error save file (" + e.toString() + ").");
      return false;
    }

    source.setChanged(false);
    return true;
  }

  /**
   * Run the project in a separate thread.
   **/
  static private void run_internal(String projectName) {
    Loader loader;
    Class projectClass;
    Method m;
    boolean start;
    
    console.println("Running project...");
    start = true;
    try {
      loader = new Loader(projectDirectory);
      projectClass = loader.loadClass(projectName);
      m = projectClass.getMethod( "main", new Class[] {(new String[0]).getClass()} );
      runThread = new Runner(m, console.writer);
      runThread.start();
      runThread.join();
      synchronized (compilationThread) {
        runThread = null;
      }
      start = false;
    }
    catch (ClassNotFoundException e) {
      console.println("Class not found: " + projectName + ".");
    }
    catch (NoSuchMethodException e) {
      if (start)
        console.println("Method not found: main(String[] args).");
    }
    catch (InterruptedException e) {
      console.println("Program interrupted.");
    }
  }
  
  /**
   * Run the project in a separate process.
   **/
  private static void run_external(String projectName) {
    Runtime runtime = Runtime.getRuntime();
    try {
      // Invoke the java byte-code interpreter in a child process
      console.println("Executing project.");
      Process p = runtime.exec(new String[] {
        "java", "-classpath",
          (projectDirectory +
           System.getProperty("file.separator") + "classes" +
           System.getProperty("file.separator") +
           System.getProperty("path.separator") +
           System.getProperty("java.class.path")),
          /*"TD",*/ projectName
          });
      
      synchronized (compilationThread) {
        process = p;
      }

      // Redirect stdout and stderr to the console
      final InputStream os = p.getInputStream();
      final InputStream es = p.getErrorStream();
            
      Thread ot = new Thread() {
        public void run() {
          int n;
          try {
            while ((n = os.read()) != -1) {
              console.write(n);
              if (n == '\n') {
                console.flush();
              }
            }
          }
          catch (IOException e) {
          }
        }
      };
      Thread et = new Thread() {
        public void run() {
          int n;
          try {
            while ((n = es.read()) != -1) {
              console.write(n);
              if (n == '\n') {
                console.flush();
              }
            }
          }
          catch (IOException e) {
          }
        }
      };
      ot.start();
      et.start();
      
      // Wait for the process to complete
      int status = -1;
      while (status == -1) {
        try {
          status = process.waitFor();
        }
        catch (InterruptedException e) {
        }
      }
      
      synchronized (compilationThread) {
        process = null;
      }
      
      if (status == 0) {
        console.println("Project terminated normally.");
      } else {
        console.println("Project terminated abnormally with code " +
                        status + ".");
      }
    } catch (Exception e) {
      console.println("Cannot execute project (" + e.toString() + ").");
    }
  }

  private static void run(String projectName) {
    if (runExec)
      run_external(projectName);
    else
      run_internal(projectName);
  }

  /**
   * Find routine.
   **/
  static int direction = 1;
  static void find(int dir) {
    String what = findField.getText().trim();
    String src = source.getText();
    int beg = source.getSelectionStart();
    int end = source.getSelectionEnd();
    int len = src.length();

    if (dir != 0) {
      direction = dir;
    }
    
    findStatus.setText("");
    if (len > 0) {
      if (direction > 0) {
        int start = (beg == end) ? 0 : (beg + 1);
        int n = src.indexOf(what, start);
        
        if (n >= 0 || (start > 0 && (n = src.indexOf(what, 0)) >= 0)) {
          source.select(n, n + what.length());
        } else {
          findStatus.setText("Not found");
        }
      } else {
        int start = (beg == end) ? len - 1 : (beg - 1);
        int n = src.lastIndexOf(what, start);
        
        if (n >= 0 || (start < (len - 1) &&
                       (n = src.lastIndexOf(what, len - 1)) >= 0)) {
          source.select(n, n + what.length());
        } else {
          findStatus.setText("Not found");
        }
      }
    } else {
      findStatus.setText("Not found");
    }
  }

  static public void main(String[] args) {
    // Set the compilation thread
    compilationThread = Thread.currentThread();

    runExec = ( (args.length > 0) && (args[0].equals("exec")) );
    
    // Open dialog
    openFrame = new Frame("Open");
    Label openLabel = new Label("Enter a class name:");
    final Label openStatus = new Label("                                   ");
    final Button openOkButton = new Button("Ok");
    final Button openCancelButton = new Button("Cancel");
    final TextField openField = new TextField();
    openFrame.setBackground(backgroundColor);
    openField.setBackground(Color.white);
    openFrame.addWindowListener(new WindowAdapter() {
      public void windowClosing(WindowEvent e) {
        openFrame.setVisible(false);
      }
    });
    ActionListener openOkAction = new ActionListener() {
      public void actionPerformed(ActionEvent e) {
        // Get the name
        String s = openField.getText().trim();
        
        // Test that the name is a valid java identifier
        int len = s.length();
        
        if (len > 0  && Character.isJavaIdentifierStart(s.charAt(0))) {
          for (int i = 0 ; i < s.length() ; ++i) {
            if (!Character.isJavaIdentifierPart(s.charAt(i))) {
              openStatus.setText("Illegal class name");
              return;
            }
          }
          openStatus.setText("");
          open(false, false, s, -1);
          openFrame.setVisible(false);
        } else {
          openStatus.setText("Illegal class name");
        }
      }
    };
    
    openField.addKeyListener(new KeyAdapter() {
      public void keyPressed(KeyEvent e) {
        openStatus.setText("");
        if (e.getKeyCode() == 27) {
          openFrame.setVisible(false);
        }
      }
    });
    
    openField.addActionListener(openOkAction);
    openOkButton.addActionListener(openOkAction);
    openCancelButton.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent e) {
        openFrame.setVisible(false);
      }
    });
    
    openField.setFont(guiFont);
    openLabel.setFont(guiFont);
    openOkButton.setFont(guiFont);
    openCancelButton.setFont(guiFont);
    openFrame.setSize(400, 90);
    openFrame.setLocation(10, 30);
    openFrame.setLayout(new GridBagLayout());
    GridBagConstraints c = new GridBagConstraints();
    c.insets = new Insets(2, 2, 2, 2);
    c.gridx = 0; c.gridy = 0;
    c.gridwidth = 1; c.gridheight = 1;
    c.weightx = 0.0; c.weighty = 0.0;
    c.fill = GridBagConstraints.NONE;
    openFrame.add(openLabel, c);
    c.gridx = 1; c.gridy = 0;
    c.gridwidth = 3; c.gridheight = 1;
    c.weightx = 1.0;
    c.fill = GridBagConstraints.BOTH;
    openFrame.add(openField, c);
    c.gridx = 0; c.gridy = 1;
    c.gridwidth = 2;
    openFrame.add(openStatus, c);
    c.fill = GridBagConstraints.NONE;
    c.weightx = 0.0;
    c.gridx = 2; c.gridy = 1;
    c.gridwidth = 1;
    openFrame.add(openOkButton, c);
    c.gridx = 3; c.gridy = 1;
    c.gridwidth = 1;
    openFrame.add(openCancelButton, c);

    // Find dialog
    findFrame = new Frame("Find");
    Label findLabel = new Label("Find:");
    final Button findPrevButton = new Button("Previous");
    final Button findNextButton = new Button("Next");
    final Button findCancelButton = new Button("Cancel");
    findFrame.setBackground(backgroundColor);
    findField.setBackground(Color.white);
    findFrame.addWindowListener(new WindowAdapter() {
      public void windowClosing(WindowEvent e) {
        findFrame.setVisible(false);
      }
    });
    ActionListener findPrevAction = new ActionListener() {
      public void actionPerformed(ActionEvent e) {
        find(-1);
      }
    };
    
    ActionListener findNextAction = new ActionListener() {
      public void actionPerformed(ActionEvent e) {
        find(+1);
      }
    };
    
    ActionListener findDefaultAction = new ActionListener() {
      public void actionPerformed(ActionEvent e) {
        find(0);
      }
    };
    
    findField.addKeyListener(new KeyAdapter() {
      public void keyPressed(KeyEvent e) {
        findStatus.setText("");
        if (e.getKeyCode() == 27) {
          findFrame.setVisible(false);
        }
      }
    });

    findField.addActionListener(findDefaultAction);
    findPrevButton.addActionListener(findPrevAction);
    findNextButton.addActionListener(findNextAction);
    findCancelButton.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent e) {
        findFrame.setVisible(false);
      }
    });
    
    findField.setFont(guiFont);
    findLabel.setFont(guiFont);
    findPrevButton.setFont(guiFont);
    findNextButton.setFont(guiFont);
    findCancelButton.setFont(guiFont);
    findFrame.setSize(400, 90);
    findFrame.setLocation(10, 30);
    findFrame.setLayout(new GridBagLayout());
    c.gridx = 0; c.gridy = 0;
    c.gridwidth = 1; c.gridheight = 1;
    c.weightx = 0.0; c.weighty = 0.0;
    c.fill = GridBagConstraints.NONE;
    findFrame.add(findLabel, c);
    c.gridx = 1; c.gridy = 0;
    c.gridwidth = 4; c.gridheight = 1;
    c.weightx = 1.0;
    c.fill = GridBagConstraints.BOTH;
    findFrame.add(findField, c);
    c.gridx = 0; c.gridy = 1;
    c.gridwidth = 2;
    findFrame.add(findStatus, c);
    c.fill = GridBagConstraints.NONE;
    c.weightx = 0.0;
    c.gridx = 2; c.gridy = 1;
    c.gridwidth = 1;
    findFrame.add(findPrevButton, c);
    c.gridx = 3; c.gridy = 1;
    c.gridwidth = 1;
    findFrame.add(findNextButton, c);
    c.gridx = 4; c.gridy = 1;
    c.gridwidth = 1;
    findFrame.add(findCancelButton, c);

    // Save dialog
    final Frame saveFrame = new Frame("Save");
    saveDialog = new Dialog(saveFrame, "Save", true);
    saveLabel = new Label("                                                ");
    final Button saveYesButton = new Button("Yes");
    final Button saveNoButton = new Button("No");
    saveFrame.setBackground(backgroundColor);
    saveDialog.setBackground(backgroundColor);

    ActionListener saveYesAction = new ActionListener() {
      public void actionPerformed(ActionEvent e) {
        save();
        saveDialog.setVisible(false);
      }
    };
    
    ActionListener saveNoAction = new ActionListener() {
      public void actionPerformed(ActionEvent e) {
        saveDialog.setVisible(false);
      }
    };
    
    saveYesButton.addActionListener(saveYesAction);
    saveNoButton.addActionListener(saveNoAction);
    
    saveLabel.setFont(guiFont);
    saveYesButton.setFont(guiFont);
    saveNoButton.setFont(guiFont);
    saveDialog.setSize(200, 90);
    saveDialog.setLocation(10, 30);
    saveDialog.setLayout(new GridBagLayout());
    c.gridx = 0; c.gridy = 0;
    c.gridwidth = 3; c.gridheight = 1;
    c.weightx = 1.0; c.weighty = 0.0;
    c.fill = GridBagConstraints.BOTH;
    saveDialog.add(saveLabel, c);
    c.gridx = 0; c.gridy = 1;
    c.gridwidth = 1;
    saveDialog.add(new Label(""), c);
    c.weightx = 0.0; c.weighty = 0.0;
    c.fill = GridBagConstraints.NONE;
    c.anchor = GridBagConstraints.EAST;
    c.gridx = 1; c.gridy = 1;
    c.gridwidth = 1;
    saveDialog.add(saveNoButton, c);
    c.gridx = 2; c.gridy = 1;
    c.gridwidth = 1;
    saveDialog.add(saveYesButton, c);
    
    // Console
    messages.setEditable(false);
    
    // Project
    openProject();
//    TD.initTD();
    
    // Actions
    runMenuItem.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent e) {
        synchronized (compilationThread) {
          // Notify the compilation thread to start executing the program
          compilationThread.notify();
        }
      }
    });

    stopMenuItem.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent e) {
        synchronized (compilationThread) {
          if (runThread != null) {
            runThread.stop();
          }
          // Stop the process
          if (process != null) {
            process.destroy();
          }
        }
      }
    });

    openMenuItem.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent e) {
        openFrame.show();
      }
    });

    saveMenuItem.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent e) {
        if (save()) {
          console.println("File \"" + currentClass +
                         javaExtension + "\" saved.");
        } else {
          console.println("Cannot save file \"" + currentClass +
                         javaExtension + "\".");
        }
      }
    });

    closeMenuItem.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent e) {
        close();
      }
    });

    findMenuItem.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent e) {
        findFrame.show();
      }
    });

    nextErrorMenuItem.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent e) {
	nextError();
      }
    });

    quitMenuItem.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent e) {
	saveDialog();
	exit();
      }
    });

    copyMenuItem.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent e) {
        source.copy();
      }
    });
    
    cutMenuItem.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent e) {
        source.cut();
      }
    });
    
    pasteMenuItem.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent e) {
        source.paste();
      }
    });
    
    bolMenuItem.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent e) {
        source.beginningOfLine();
      }
    });
    
    eolMenuItem.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent e) {
        source.endOfLine();
      }
    });
    
    insertMenuItem.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent e) {
        source.insertLine();
      }
    });
    
    deleteMenuItem.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent e) {
        source.deleteChar();
      }
    });
    
    killMenuItem.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent e) {
        source.killLine();
      }
    });
    
    messages.addTextListener(new TextListener() {
      public void textValueChanged(TextEvent e) {
      }
    });

    source.setBackground(Color.white);
    source.setForeground(Color.black);
    source.setFont(textFont);
    messages.setBackground(Color.white);
    messages.setForeground(Color.black);

    // Container
    sourceFrame.addWindowListener(new WindowAdapter() {
      public void windowClosing(WindowEvent e) {
	saveDialog();
	exit();
      }
    });
    
    // Style
    sourceFrame.setSize(600, 450);
    sourceFrame.setLocation(10, 30);
    sourceFrame.setFont(guiFont);
    sourceFrame.setBackground(backgroundColor);
    source.setFont(new Font("SansSerif", Font.BOLD, 14));
    messages.setFont(new Font("Monospaced", Font.PLAIN, 12)  );
    nextErrorMenuItem.setEnabled(false);
    messages.setBackground(Color.white);

    // Menu bar
    fileMenu.setFont(guiFont);
    
    openMenuItem.setFont(guiFont);
    saveMenuItem.setFont(guiFont);
    closeMenuItem.setFont(guiFont);
    quitMenuItem.setFont(guiFont);

    closeMenuItem.setEnabled(false);
    
    fileMenu.add(openMenuItem);
    fileMenu.add(saveMenuItem);
    fileMenu.add(closeMenuItem);
    fileMenu.addSeparator();
    fileMenu.addSeparator();
    fileMenu.add(quitMenuItem);
    
    Menu editMenu = new Menu("Edit");
    editMenu.setFont(guiFont);
    copyMenuItem.setFont(guiFont);
    cutMenuItem.setFont(guiFont);
    pasteMenuItem.setFont(guiFont);
    bolMenuItem.setFont(guiFont);
    eolMenuItem.setFont(guiFont);
    insertMenuItem.setFont(guiFont);
    deleteMenuItem.setFont(guiFont);
    killMenuItem.setFont(guiFont);
    findMenuItem.setFont(guiFont);

    editMenu.setFont(guiFont);
    editMenu.add(copyMenuItem);
    editMenu.add(cutMenuItem);
    editMenu.add(pasteMenuItem);
    editMenu.add(bolMenuItem);
    editMenu.add(eolMenuItem);
    editMenu.add(insertMenuItem);
    editMenu.add(deleteMenuItem);
    editMenu.add(killMenuItem);
    editMenu.addSeparator();
    editMenu.add(findMenuItem);
    
    Menu projectMenu = new Menu("Project");
    projectMenu.setFont(guiFont);
    runMenuItem.setFont(guiFont);
    stopMenuItem.setFont(guiFont);
    nextErrorMenuItem.setFont(guiFont);

    stopMenuItem.setEnabled(false);
    projectMenu.setFont(guiFont);
    projectMenu.add(runMenuItem);
    projectMenu.add(stopMenuItem);
    projectMenu.add(nextErrorMenuItem);
    
    MenuBar menuBar = new MenuBar();
    menuBar.add(fileMenu);
    menuBar.add(editMenu);
    menuBar.add(projectMenu);
    menuBar.setFont(guiFont);
    
    sourceFrame.setMenuBar(menuBar);

    // Layout
    sourceFrame.setLayout(new GridBagLayout());
    c.fill = GridBagConstraints.BOTH;
    c.gridx = 0; c.gridy = 0;
    c.gridwidth = 5; c.gridheight = 6;
    c.weightx = c.weighty = 6.0;
    sourceFrame.add(source, c);

    c.gridx = 0; c.gridy = 7;
    c.gridwidth = 5; c.gridheight = 1;
    c.weightx = c.weighty = 0.0;
    sourceFrame.add(messages, c);
      
    // Initial content of the main class
    open(false, true, projectName, -1);
    File dir = new File(projectDirectory);
    String[] files = dir.list(new FilenameFilter() {
      public boolean accept(File dir, String name) {
        return name.endsWith(javaExtension);
      }
    });
    for (int i = 0 ; i < files.length ; ++i) {
      setClass(files[i].substring(0,
                                  files[i].length() - javaExtension.length()));
    }
    setClass(projectName);
    
    // Display the windows
    sourceFrame.show();

    // Wait for compile notifications
    for (;;) {
      synchronized (compilationThread) {
        try {
          compilationThread.wait();
        }
        catch (Exception e) {
        System.out.println("compilationThread : "+e);
        }
      }

      // Save the file, compile it, then execute it
      synchronized (compilationThread) {
        openMenuItem.setEnabled(false);
        saveMenuItem.setEnabled(false);
        closeMenuItem.setEnabled(false);
        cutMenuItem.setEnabled(false);
        copyMenuItem.setEnabled(false);
        pasteMenuItem.setEnabled(false);
        bolMenuItem.setEnabled(false);
        eolMenuItem.setEnabled(false);
        insertMenuItem.setEnabled(false);
        deleteMenuItem.setEnabled(false);
        killMenuItem.setEnabled(false);
        findMenuItem.setEnabled(false);
        runMenuItem.setEnabled(false);
        nextErrorMenuItem.setEnabled(false);
        for (int i = 0 ; i < classItems.size() ; ++i) {
          MenuItem item = (MenuItem) classItems.elementAt(i);
          item.setEnabled(false);
        }
        
        findFrame.setVisible(false);
        openFrame.setVisible(false);
        
        source.setEnabled(false);
        messages.setEnabled(false);
        openFrame.setVisible(false);
      }
      if (save()) {
        console.reset();
        console.println("Compiling project.");
        if (compile(console)) {
          stopMenuItem.setEnabled(true);
          run(projectName);
          stopMenuItem.setEnabled(false);
        } else {
          error = 0;
          nextErrorMenuItem.setEnabled(true);
          nextError();
        }
      }

      synchronized (compilationThread) {
        openMenuItem.setEnabled(true);
        saveMenuItem.setEnabled(true);
        closeMenuItem.setEnabled(!currentClass.equals(projectName));
        cutMenuItem.setEnabled(true);
        copyMenuItem.setEnabled(true);
        pasteMenuItem.setEnabled(true);
        bolMenuItem.setEnabled(true);
        eolMenuItem.setEnabled(true);
        insertMenuItem.setEnabled(true);
        deleteMenuItem.setEnabled(true);
        killMenuItem.setEnabled(true);
        findMenuItem.setEnabled(true);
        runMenuItem.setEnabled(true);
        nextErrorMenuItem.setEnabled(true);
        for (int i = 0 ; i < classItems.size() ; ++i) {
          MenuItem item = (MenuItem) classItems.elementAt(i);
          item.setEnabled(true);
        }
        
        source.setEnabled(true);
        messages.setEnabled(true);
        sourceFrame.show();
      }

      // Do some cleanup
      Runtime runtime = Runtime.getRuntime();
      runtime.gc();
      runtime.runFinalization();
    }
  }
}
