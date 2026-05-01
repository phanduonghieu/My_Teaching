package org.madore.damlengine;

import org.w3c.dom.*;

public class TodoXemptyAttr extends TodoAttr {

    public static class Factory extends TodoAttr.Factory {
	@Override
	public TodoXemptyAttr newItem(Attr attr, Element owner,
				      Context ctx,
				      TodoItem caller) {
	    return new TodoXemptyAttr(attr, owner, ctx, caller);
	}
    }

    public TodoXemptyAttr(Attr attr, Element owner,
			  Context ctx,
			  TodoItem caller) {
	super(attr, owner, ctx, caller);
    }

    @Override
    public void handle() {
	this.owner.removeAttributeNode(this.attr);
	this.owner.appendChild(ctx.doc.createComment(" EMPTY "));
    }

}
