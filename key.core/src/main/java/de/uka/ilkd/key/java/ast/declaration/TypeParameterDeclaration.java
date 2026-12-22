package de.uka.ilkd.key.java.ast.declaration;

import org.key_project.util.ExtList;
import org.key_project.util.collection.ImmutableList;

import de.uka.ilkd.key.java.ast.ProgramElement;
import de.uka.ilkd.key.java.ast.abstraction.KeYJavaType;
import de.uka.ilkd.key.java.ast.abstraction.TypeParameter;
import de.uka.ilkd.key.java.ast.reference.TypeReference;
import de.uka.ilkd.key.java.visitor.Visitor;
import de.uka.ilkd.key.logic.ProgramElementName;

public class TypeParameterDeclaration extends TypeDeclaration implements TypeParameter {

    //TODO: look into transformation into some `BoundIntersection` type similar to `Exends` in `ClassDeclaration`
    protected final ImmutableList<TypeReference> bounds;

    public TypeParameterDeclaration(ProgramElementName name, boolean parentIsInterfaceDeclaration, ImmutableList<TypeReference> bounds) {
                super(new Modifier[0], name, name, new MemberDeclaration[0], parentIsInterfaceDeclaration, false);
                this.bounds = bounds;
            }
    
    public TypeParameterDeclaration(ExtList children, ProgramElementName name, ImmutableList<TypeReference> bounds) {
        super(children, name, name, false);
        this.bounds = bounds;
    }

    @Override
    public boolean isInterface() {
        return false;
    }

    @Override
    public int getChildCount() {
        int count = 0;

        if (name != null) {
            count++;
        }

        // TODO: look into `Implements` and `Extends` that are used in `ClassDeclaration` and maybe add only one child for bounds
        // maybe as `BoundIntersection` or similar
        if (bounds != null) {
            count += bounds.size();
        }
        return count;
    }

    @Override
    public ProgramElement getChildAt(int index) {
        int len;
        if (name != null) {
            if (index == 0) {
                return name;
            }
            index--;
        }
        if (bounds != null) {
            len = bounds.size();
            if (len > index) {
                bounds.get(index);
            }
            index -= len;
        }

        throw new ArrayIndexOutOfBoundsException();
    }

    @Override
    public void visit(Visitor v) {
        v.performActionOnTypeParameterDeclaration(this);
    }

    @Override
    public String getParameterName() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getParameterName'");
    }

    @Override
    //TODO: include Object as implicit bound??
    public int getBoundCount() {
        if (bounds == null) {
            return 0;
        }

        return this.bounds.size();
    }

    @Override
    public TypeReference getBound(int index) {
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

    public ImmutableList<TypeReference> getBounds() {
        return bounds;
    }

}
