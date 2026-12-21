# AI Boom Stock DCA Simulator

A Java program that simulates dollar-cost averaging (DCA) into major AI-boom
companies using real historical price data, with an R/ggplot2 visualization of
how each investment would have grown over time.

## What it does

Dollar-cost averaging means investing a fixed amount at regular intervals
regardless of the share price. This simulator models that strategy:

- The user picks a company (from 10 major AI-boom stocks) and a monthly
  investment amount
- The program reads that stock's historical monthly prices from a CSV file
- It simulates buying shares every month with the fixed amount, tracking total
  shares accumulated, total cash invested, final portfolio value, and profit
- An R script visualizes price trends and DCA portfolio growth across all 10
  companies using ggplot2

## Companies tracked

AAPL, AMD, AMZN, GOOGL, IBM, META, MSFT, NVDA, ORCL, TSLA — each with its own
historical price CSV.

## Example visualization

![DCA growth across companies](growth.png)

## How it works

**Java (`StockDCASimulator.java`)**
- Reads user input (ticker and monthly investment) with input validation
- Parses the matching CSV file, handling the header row and malformed lines
- Walks through the monthly prices, buying shares each period and accumulating
  totals
- Reports total shares, cash spent, final portfolio value, and profit

**R (ggplot2)**
- Loads the price data and plots price trends and DCA portfolio growth across
  all 10 companies

## Setup & usage

**Run the simulator (Java):**
```
javac StockDCASimulator.java
java StockDCASimulator
```
Then follow the prompts to enter a ticker (e.g. NVDA) and a monthly investment
amount.

**Generate the visualization (R):**
Run the R script (requires the `ggplot2` package) to produce `growth.png`.

## Notes

- Price data is historical and for educational use only; this is not investment
  advice.
- The simulation ignores transaction fees and taxes.