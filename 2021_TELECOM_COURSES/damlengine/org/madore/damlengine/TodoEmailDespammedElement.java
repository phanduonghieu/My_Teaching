package org.madore.damlengine;

import java.util.ArrayList;
import org.w3c.dom.*;

public final class TodoEmailDespammedElement extends TodoDefaultElement {

    public static class Factory extends TodoElement.Factory {
	@Override
	public TodoEmailDespammedElement newItem(Element node,
						 Context ctx,
						 TodoItem caller) {
	    return new TodoEmailDespammedElement(node, ctx, caller);
	}
    }

    public TodoEmailDespammedElement(Element node,
				  Context ctx,
				  TodoItem caller) {
	super(node, ctx, caller);
    }

    @Override
    public void handleNodeOnly() {
	Element out0 = ctx.doc.createElementNS(DamlEngine.XHTML_NS, "code");
	Element out;
	if ( node.getAttributeNS(null, "nolink").equals("") ) {
	    out = ctx.doc.createElementNS(DamlEngine.XHTML_NS, "a");
	    out.appendChild(out0);
	    out.setAttributeNS(null, "class", "despammed-address");
	} else
	    out = out0;
	String lang = LangHelper.getLangNorec(node);
	if ( lang != null )
	    LangHelper.setLangNorec(out, lang);
	{
	    String classAtt = node.getAttributeNS(null, "class");
	    if ( ! classAtt.equals("") )
		out0.setAttributeNS(null, "class",
				    "despammed-email "+classAtt);
	    else
		out0.setAttributeNS(null, "class", "despammed-email");
	}
	ArrayList<Node> childList = getChildList(node);
	ArrayList<TodoElement> toProcess
	    = new ArrayList<TodoElement>(childList.size()+8);
	for ( Node child : childList ) {
	    out0.appendChild(child);
	    if ( child.getNodeType() == Node.ELEMENT_NODE ) {
		TodoElement it
		    = TodoElement.getTodoElement((Element)child, this.ctx, this);
		toProcess.add(it);
	    }
	}
	node.getParentNode().replaceChild(out, node);
	this.ownerDeque.registerAtStart(toProcess);
    }

}
