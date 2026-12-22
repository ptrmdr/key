package de.uka.ilkd.key.java.ast.abstraction;

import de.uka.ilkd.key.java.ast.reference.TypeReference;

/**
 * @author Tobias Gutzmann
 *
 */
public interface TypeParameter extends ClassType {
    public String getParameterName();
	
	/**
	 * Guaranteed to be >= 1. Implementations of 
	 * this class make sure that at least 
	 * java.lang.Object is declared.
	 * @return The number of bounds.
	 */
	public int getBoundCount();

	/**
	 *
	 * @param index
	 * @return the bound at index
	 */
	public TypeReference getBound(int index);
}
