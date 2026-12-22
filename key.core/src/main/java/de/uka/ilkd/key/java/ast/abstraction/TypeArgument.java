package de.uka.ilkd.key.java.ast.abstraction;

import de.uka.ilkd.key.java.ast.reference.TypeReference;

// TODO: support for wildcards
public interface TypeArgument {
    public String getTypeName();

    public TypeReference getTypeReference();

	public boolean isTypeVariable();
	

}
