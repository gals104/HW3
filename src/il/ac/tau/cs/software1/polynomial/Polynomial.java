package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	//Question 1: fields that represent the polynomial, and builders
	private double[] coefficients;
	private int degree;

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		//Question 1: implement
		this.coefficients = new double[1];
		this.coefficients[0] = 0;
		this.degree = 0;
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		//Question 1: implement
		int leng = coefficients.length;
		this.coefficients = new double[leng];
		this.degree = 0;
		for (int i = 0; i < leng; i++) {
			this.coefficients[i] = coefficients[i];
			if (this.coefficients[i] != 0) {this.degree = i;}
		}
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		// Question 1: implement
		return this.degree;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		//Question 1: implement
		if (n > this.degree) {return 0.0;}
		else {return this.coefficients[n];}
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		// Question 2: implement
		//add c as coefficient of x^n
		if (n >= this.coefficients.length) {
			double[] temp = new double[n + 1];
			for (int i = 0; i < this.coefficients.length; i++) {
				temp[i] = this.coefficients[i];
			}
			this.coefficients = temp;
		}
		this.coefficients[n] = c;
		//update the degree
		if ((c != 0) && (n > this.degree)) {this.degree = n;}
		else if ((c == 0) && (n == this.degree)) {
			int i = this.degree;
			while (i > 0) {
				if (this.coefficients[i] == 0){ i -= 1;}
				else {break;}
			}
			this.degree = i;
		}		
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		//Question 3: implement
		int new_degree = polynomial.getDegree();
		if (this.degree > new_degree) {new_degree = this.degree;}
		double[] sum = new double[new_degree + 1];
		for (int i = 0; i <= new_degree; i++){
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
		//Question 3: implement
		if (a == 0) {return new Polynomial();}
		double[] result = new double[this.degree + 1];
		for (int i = 0; i <= this.degree; i++){
			result[i] = a * this.getCoefficient(i);
		}
		return new Polynomial(result);
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		//Question 4: implement
		double result = 0;
		double power = 1;
		for (int i = 0; i <= this.degree; i++) {
			result += getCoefficient(i) * power;
			power *= x;
		}
		return result;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		//Question 5: implement
		if (this.degree == 0) {return new Polynomial();}
		double[] derivative = new double[this.degree];
		for (int i = 1; i <= this.degree; i++){
			derivative[i - 1] = i * this.getCoefficient(i);
		}
		return new Polynomial(derivative);
		
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		//Question 6: implement
		Polynomial derivation = this.getFirstDerivation();//first derivation
		if (derivation.computePolynomial(x) == 0) {
			derivation = derivation.getFirstDerivation();//second derivation
			if (derivation.computePolynomial(x) != 0){
				return true;
			}
		} 
		return false;
	}
}
