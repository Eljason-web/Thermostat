Lab #1
Write a Java program that performs the actions specified in the option.

Program requirements:

The program must launch, execute, and produce results correctly. It must not return errors. The program must be functional at the time of testing; the fact that it was working five minutes ago, at home, or in a parallel universe is no excuse.
The expression must be evaluated in accordance with the rules for evaluating mathematical expressions (the order of operations must be observed, etc.).
The program must use mathematical functions from the Java standard library.
Calculation of the next element of a two-dimensional array must be implemented as a separate static method.
The result of evaluating the expression must be output to the standard output stream as a matrix with elements in the format specified in the option. Implement the matrix output as a separate static method.
The program must be packed into an executable jar archive.
The program execution must be demonstrated on the server helios.
Notes:

If the option suggests identical array names, add "1" to the name of one of them.
If the calculation sometimes results in NaN, it might be as expected.
Enter the option: 
3
Create a one-dimensional array q of type int . Fill it with odd numbers from 1 to 21 inclusive in ascending order.
Create a one-dimensional array x of type double. Fill it with 19 random numbers ranging from -4.0 to 11.0.
Create a two-dimensional array q of size 11x19. Calculate its elements using the following formula (where x = x[j]):
if q[i] = 17, thenq[ i ] [ j ] = Math.PI * Math.pow(Math.tan(x[j] / 2.0) + 2, 3);
if q[i] ∈ {3, 5, 7, 11, 19}, then ; q[ i ] [ j ] = Math.cbrt( Math.sin( Math.pow(Math.PI * (x[j] - 0.25), 3)))
for other values ​​of q[i]: q[i][j]= Math.atan(1.0 / Math.exp(Math.abs(x[j]))).
Print the resulting array in three-decimal format.
