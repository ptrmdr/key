package de.uka.ilkd.key.java.ast.abstraction;

public interface Generic {
	
	/**
	 * @return The number of type parameters.
	 */
	int getTypeParameterCount();
	/**
	 *
	 * @param index
	 * @return the type parameter.
	 */
	TypeParameter getTypeParameterAt(int index);
}
