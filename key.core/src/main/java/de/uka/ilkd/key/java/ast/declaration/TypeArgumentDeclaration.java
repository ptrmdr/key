package de.uka.ilkd.key.java.ast.declaration;

import de.uka.ilkd.key.java.ast.JavaNonTerminalProgramElement;
import de.uka.ilkd.key.java.ast.ProgramElement;
import de.uka.ilkd.key.java.ast.abstraction.TypeArgument;
import de.uka.ilkd.key.java.ast.reference.TypeReference;
import de.uka.ilkd.key.java.visitor.Visitor;

public class TypeArgumentDeclaration extends JavaNonTerminalProgramElement implements TypeArgument {

    private final TypeReference typeReference;

    public TypeArgumentDeclaration(TypeReference t) {
        this.typeReference = t;
    }

    @Override
    public String getTypeName() {
        return typeReference.getName();
    }

    @Override
    public boolean isTypeVariable() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'isTypeVariable'");
    }

    @Override
    public TypeReference getTypeReference() {
        return typeReference;
    }

    @Override
    public int getChildCount() {
        return typeReference == null ? 0 : 1;
    }

    @Override
    public ProgramElement getChildAt(int index) {
        if (typeReference == null || index != 0) {
            throw new ArrayIndexOutOfBoundsException();
        }

        return typeReference;
    }

    @Override
    public void visit(Visitor v) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }
}
