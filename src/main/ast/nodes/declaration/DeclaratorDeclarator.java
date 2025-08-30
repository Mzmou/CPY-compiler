package main.ast.nodes.declaration;

import main.ast.nodes.IdentifierNode;
import main.visitor.IVisitor;

public class DeclaratorDeclarator extends DirectDeclarator {
    public DeclaratorDeclarator(Declarator declarator) {
        this.declarator = declarator;
    }

    public Declarator getDeclarator() {
        return declarator;
    }

    public void setDeclarator(Declarator declarator) {
        this.declarator = declarator;
    }

    //IdentifierNode identifierNode;
//
//    public DeclaratorDeclarator(IdentifierNode identifierNode) {
//        this.identifierNode = identifierNode;
//    }
    private Declarator declarator;

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
