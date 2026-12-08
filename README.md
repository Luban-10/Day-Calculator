# Day Calculator

A small tool that finds the time between two dates. Enter a start date and an end date, and it shows:

- the span in **years, months and days**
- the span in **total months and days**
- the **total number of days**

**Live demo:** https://YOUR-USERNAME.github.io/day-calculator/

## Example

| From | To | Result |
|---|---|---|
| Nov 15, 2020 | Apr 10, 2026 | 5 years, 4 months, 26 days (1972 days in total) |
| Jan 15, 2020 | Jan 10, 2021 | 0 years, 11 months, 26 days (361 days in total) |

## Two versions

| File | What it is |
|---|---|
| `index.html` | Web app (HTML, CSS, JavaScript). Runs in the browser. |
| `dayCalculator.java` | Original console version written in Java. |

The Java version came first. The web version is a port of the same logic to JavaScript, with the same helper method names.

## How it works

1. **Total days:** the days left in the start year, plus every full year in between (365 or 366), plus the days passed in the end year.
2. **Years, months, days:** it counts the total months between the two dates first. If the end day is smaller than the start day, it subtracts one month and borrows the days from the month before the end month. Then `years = totalMonths / 12` and `months = totalMonths % 12`.
3. **Leap years:** a year is a leap year if it is divisible by 400, or divisible by 4 but not by 100.

## Input checks

- The year must have 4 digits
- The month must be a real month (a dropdown on the web, a name in Java)
- The day must exist in that month, including 29 February only in leap years
- The end date cannot be before the start date
- Typing letters instead of numbers shows an error and does not crash the program

## Run the Java version

You need Java installed.

```
javac dayCalculator.java
java dayCalculator
```

Enter the year, month name (for example `november`) and day for the start date, then the same for the end date.

## Run the web version

Open `index.html` in any browser. No install is needed.

## What I learned

This was my first real project, after practising a lot of competitive programming. It taught me how to:

- split logic into small methods
- validate input from a real user
- find and fix edge-case bugs (month borrowing, leap years)
- port a program from Java to JavaScript
- publish a project with GitHub and GitHub Pages

## Ideas for next steps

- Age calculator that uses today's date automatically
- Day of the week for any date
- Days until the next birthday
