package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	// coefficients[i] is the coefficient of x^i.
	// The array always has at least one cell, and it may end with zeros
	// (for example after setCoefficient(5, 0.0)), so its length is NOT the degree + 1.
	private double[] coefficients;

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		coefficients = new double[] { 0.0 };
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		// Copy the array: if we only kept the caller's reference, a later change
		// to the caller's array would change this polynomial too.
		this.coefficients = new double[coefficients.length];
		for (int i = 0; i < coefficients.length; i++) {
			this.coefficients[i] = coefficients[i];
		}
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		// Scan from the highest power down; the first non-zero coefficient is the degree.
		for (int i = coefficients.length - 1; i > 0; i--) {
			if (coefficients[i] != 0) {
				return i;
			}
		}
		return 0; // only a0 can be left: a constant (or zero) polynomial
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		if (n >= coefficients.length) {
			return 0.0;
		}
		return coefficients[n];
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		if (n >= coefficients.length) {
			// The array is too short: replace it with a longer one (new cells start at 0.0)
			double[] longer = new double[n + 1];
			for (int i = 0; i < coefficients.length; i++) {
				longer[i] = coefficients[i];
			}
			coefficients = longer;
		}
		coefficients[n] = c;
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		int length = Math.max(this.getDegree(), polynomial.getDegree()) + 1;
		double[] sum = new double[length];
		for (int i = 0; i < length; i++) {
			// getCoefficient returns 0 above a polynomial's degree,
			// so polynomials of different degrees need no special case
			sum[i] = this.getCoefficient(i) + polynomial.getCoefficient(i);
		}
		return new Polynomial(sum);
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		double[] product = new double[coefficients.length];
		for (int i = 0; i < coefficients.length; i++) {
			product[i] = a * coefficients[i];
		}
		return new Polynomial(product);
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double value = 0.0;
		double power = 1.0; // x^0
		// Stop at the degree, not at the end of the array: trailing zero cells add nothing,
		// and for a huge x the power could overflow to Infinity, and 0 * Infinity is NaN
		int degree = getDegree();
		for (int i = 0; i <= degree; i++) {
			value += coefficients[i] * power; // a_i * x^i
			power *= x;                       // x^i  ->  x^(i+1)
		}
		return value;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		int degree = getDegree();
		if (degree == 0) {
			return new Polynomial(); // the derivative of a constant is 0
		}
		double[] derivative = new double[degree]; // degree drops by one
		for (int i = 1; i <= degree; i++) {
			derivative[i - 1] = i * coefficients[i]; // a_i * x^i  ->  i * a_i * x^(i-1)
		}
		return new Polynomial(derivative);
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial first = getFirstDerivation();
		Polynomial second = first.getFirstDerivation();
		return first.computePolynomial(x) == 0 && second.computePolynomial(x) != 0;
	}
}
