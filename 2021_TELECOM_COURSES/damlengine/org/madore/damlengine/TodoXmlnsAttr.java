package org.madore.damlengine;

import org.w3c.dom.*;

public class TodoXmlnsAttr extends TodoAttr {

    public static class Factory extends TodoAttr.Factory {
	@Override
	public TodoXmlnsAttr newItem(Attr attr, Element owner,
				     Context ctx,
				     TodoItem caller) {
	    return new TodoXmlnsAttr(attr, owner, ctx, caller);
	}
    }

    public TodoXmlnsAttr(Attr attr, Element owner,
			 Context ctx,
			 TodoItem caller) {
	super(attr, owner, ctx, caller);
    }

    @Override
    public void handle() {
	if ( this.attr.getName().equals("xmlns") )
	    this.owner.removeAttributeNode(this.attr);
    }

}
