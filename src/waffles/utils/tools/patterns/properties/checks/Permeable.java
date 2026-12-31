package waffles.utils.tools.patterns.properties.checks;

import waffles.utils.tools.patterns.properties.Immutable;

/**
 * A {@code Permeable} object has a translucence state.
 *
 * @author Waffles
 * @since 05 Apr 2025
 * @version 1.1
 * 
 * 
 * @see Immutable
 */
@FunctionalInterface
public interface Permeable extends Immutable
{
	/**
	 * A {@code Mutable Permeable} can change its own translucence.
	 *
	 * @author Waffles
	 * @since Dec 31, 2026
	 * @version 1.1
	 *
	 * 
	 * @see Immutable
	 * @see Permeable
	 */
	public static interface Mutable extends Permeable, Immutable.Mutable
	{
		/**
		 * Changes the translucence of the {@code Permeable}.
		 * 
		 * @param t  a translucence
		 */
		public abstract void setTranslucence(boolean t);
	}
	
	
	/**
	 * Returns the translucence of the {@code Permeable}.
	 * 
	 * @return  a translucence
	 */
	public abstract boolean isTranslucent();
}