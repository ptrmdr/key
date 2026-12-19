package de.uka.ilkd.key.java.ast.declaration;

import org.key_project.util.ExtList;
import org.key_project.util.collection.ImmutableList;

import de.uka.ilkd.key.java.ast.ProgramElement;
import de.uka.ilkd.key.java.ast.abstraction.ClassType;
import de.uka.ilkd.key.java.ast.abstraction.KeYJavaType;
import de.uka.ilkd.key.java.ast.abstraction.TypeParameter;
import de.uka.ilkd.key.java.visitor.Visitor;
import de.uka.ilkd.key.logic.ProgramElementName;

public class TypeParameterDeclaration extends TypeDeclaration implements TypeParameter {

    public final ImmutableList<ClassType> bounds;

    public TypeParameterDeclaration(ProgramElementName name, boolean parentIsInterfaceDeclaration, ImmutableList<ClassType> bounds) {
                super(new Modifier[0], name, name, new MemberDeclaration[0], parentIsInterfaceDeclaration, false);
                this.bounds = bounds;
            }
    
    public TypeParameterDeclaration(ExtList children, ProgramElementName name,
            ProgramElementName fullName, ImmutableList<ClassType> bounds) {
        super(children, name, fullName,false);
        this.bounds = bounds;
    }

    @Override
    public boolean isInterface() {
        return false;
    }

    @Override
    public int getChildCount() {
        return 0;
    }

    @Override
    public ProgramElement getChildAt(int index) {
        throw new ArrayIndexOutOfBoundsException();
    }

    @Override
    public void visit(Visitor v) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visit'");
    }

    @Override
    public String getParameterName() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getParameterName'");
    }

    @Override
    public int getBoundCount() {
        if (bounds == null) {
            return 0;
        }

        return this.bounds.size();
    }

    @Override
    public ClassType getBound(int index) {
        if (bounds == null) {
            throw new ArrayIndexOutOfBoundsException();
        }

        return bounds.get(index);
    }

    @Override
    public ImmutableList<KeYJavaType> getSupertypes() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getSupertypes'");
    }

}
