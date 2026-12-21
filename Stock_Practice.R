#Visualization of growth of AI Boom Stocks

library(tidyverse)


tickers <- c("NVDA", "AAPL", "MSFT", "GOOGL", "META",
             "TSLA", "ORCL", "IBM", "AMD", "AMZN")

all_data <- data.frame()

for (ticker in tickers) {
  data_set <- read.csv(paste0(ticker, ".csv"))     #example is "NVDA.csv"
  data_set$Date <- as.Date(data_set$Date)     #creates real data from text
  data_set$Ticker <- ticker                        #tag rows with the compny
  data_set$Growth <- data_set$Adj.Close / data_set$Adj.Close[1]   #price relative to Oct 2021
  all_data <- rbind(all_data, data_set[, c("Date", "Ticker", "Adj.Close", "Growth")])
}

ggplot(all_data, aes(x = Date, y = Growth, color = Ticker)) +
  geom_line() +
  #run this command to make individuals graphs per ticker facet_wrap(~ Ticker) +
  scale_y_log10() +
  labs(title = "Growth of AI-Boom Stocks (Oct 2021 = 1)",
       x = "Date", y = "Growth (log scale)")

ggsave("growth.png", width = 10, height = 6)
