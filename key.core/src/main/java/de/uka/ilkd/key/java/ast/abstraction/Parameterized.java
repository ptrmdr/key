package de.uka.ilkd.key.java.ast.abstraction;

public interface Parameterized {
    /**
	 * @return The number of type arguments.
	 */
	int getTypeArgumentCount();
	/**
	 *
	 * @param index
	 * @return the type argument.
	 */
	TypeArgument getTypeArgumentAt(int index);

}
