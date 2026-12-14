package com.java.Servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class CalculatorServlet
 */
@WebServlet("/calculator")
public class CalculatorServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        response.setContentType("text/html");
        response.setCharacterEncoding("UTF-8");

        PrintWriter out = response.getWriter();

        // Receive values from HTML form
        String number1 = request.getParameter("num1");
        String number2 = request.getParameter("num2");

        out.println("<html>");
        out.println("<head>");
        out.println("<title>Calculator Results</title>");
        out.println("</head>");
        out.println("<body>");

        out.println("<h1>Simple Calculator</h1>");

        // Check whether values are provided
        if (number1 == null || number2 == null
                || number1.isBlank() || number2.isBlank()) {

            out.println("<h2>Please enter both numbers!</h2>");
            out.println("<a href='calculator.html'>Go to Calculator</a>");

        } else {

            try {

                // Convert String into Integer
                int num1 = Integer.parseInt(number1);
                int num2 = Integer.parseInt(number2);

                // Perform arithmetic operations
                int addition = num1 + num2;
                int subtraction = num1 - num2;
                int multiplication = num1 * num2;

                double division = 0;

                // Display input numbers
                out.println("<h2>Calculator Results</h2>");

                out.println("<h3>First Number: " + num1 + "</h3>");
                out.println("<h3>Second Number: " + num2 + "</h3>");

                out.println("<hr>");

                // Display results
                out.println("<h3>Addition: " + addition + "</h3>");
                out.println("<h3>Subtraction: " + subtraction + "</h3>");
                out.println("<h3>Multiplication: " + multiplication + "</h3>");

                if (num2 != 0) {

                    division = (double) num1 / num2;

                    out.println("<h3>Division: " + division + "</h3>");

                } else {

                    out.println("<h3>Division: Cannot divide by zero</h3>");
                }

                out.println("<br>");
                out.println("<a href='calculator.html'>Calculate Again</a>");

            } catch (NumberFormatException e) {

                out.println("<h2>Please enter valid integer numbers!</h2>");
                out.println("<a href='calculator.html'>Go to Calculator</a>");
            }
        }

        out.println("</body>");
        out.println("</html>");
	}

}
