# Day 18 - AI-Assisted Debugging

## Topics Covered

- Using GitHub Copilot for debugging assistance
- Interpreting Java stack traces with AI
- Finding the likely source of an exception
- Reviewing and validating AI-generated suggestions

## What I Learned

AI coding assistants such as GitHub Copilot can help explain error messages, identify possible causes and suggest fixes.

A stack trace shows the exception type and the sequence of method calls that led to the error. The first application-related line is a useful place to start investigating.

AI suggestions should not be accepted without checking them. I should reproduce the error, inspect the relevant variables, understand the suggested change and run the program or tests again.

## Practical

The `DebuggingWithAI.java` file demonstrates a `NumberFormatException` caused by trying to convert non-numeric text into an integer.

The program also demonstrates a safer corrected method that handles invalid input.

## How to Practise with GitHub Copilot

1. Open `DebuggingWithAI.java` in VS Code.
2. Run the program and observe the error message.
3. Ask Copilot to explain the exception and identify the line that caused it.
4. Ask for a possible correction.
5. Compare the suggestion with the code and understand why it works.
6. Run the program again to verify the correction.

## Important

Copilot is an assistant, not a replacement for debugging. Always verify suggestions by reading the code and testing the result.

## Conclusion

I learned how AI tools can assist with debugging and how stack traces help locate errors in Java programs.
