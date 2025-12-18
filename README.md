<br />
<p align="center">
  <h1 align="center">Stock Market Simulation</h1>

  <p align="center">
   Simulate a stock exchange between traders and an exchange through proper server connections.
  </p>

## Table of Contents

* [About the Project](#about-the-project)
  * [Built With](#built-with)
* [Getting Started](#getting-started)
  * [Prerequisites](#prerequisites)
  * [Installation](#installation)
  * [Running](#running)
* [Modules](#modules)
* [Notes](#notes)
* [Evaluation](#evaluation)
* [Extras](#extras)

## About The Project

<!-- Add short description about the project here -->
The program is a stock market simulation.
It simulates a network based stock exchange, where the stock
market sits on a server and the traders are clients to the server
traders can interact with the stock exchange through the use of messages 
sent over the network.
Below is a more in depth explanation of both Stock Exchange and trader.

### Stock Exchange
This class is the main class of the stock exchange application.
It is responsible for starting the server and the message queue.
It contains a list of bids and asks, which are the orders that are currently
on the stock exchange.
It also contains a reference to the stock exchange map, which contains all the stocks and traders.
The stock exchange map is loaded from a file when the stock exchange is started.
Messages received by the server are put into a message queue.
The stock exchange functions by taking messages from this queue and then using the 
order acceptor, which is responsible for handling the orders that are received from the message queue.
The logic for the actual buying and selling are handled inside of their commands.

### Trader
This class is the main class of the trader application.
It creates a TraderBotManager object, which in turn creates a list of TraderBot objects.
The TraderBotManager object then starts all the TraderBot objects in the list,
which in turn start sending random orders to the stock exchange.
The TraderBotManager object can also stop all the TraderBot objects in the list,
which in turn stop sending random orders to the stock exchange.
## Getting Started

To get a local copy up and running follow these simple steps.


### Prerequisites

* [Java 17](https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html) or higher
* [Maven 3.6](https://maven.apache.org/download.cgi) or higher

### Installation

1. Navigate to the `stocks` directory
2. Clean and build the project using:
```sh
mvn install
```

### Running

<!--
Describe how to run your program here. These should be a few very simple steps.
In order to
In order to run the stock app we first want to start the stock exchange/server.
To run the Stock Exchange/server, navigate to the application-stock directory, From here navigate to stockapp/StockAppMain.java and run the main method.
Next we want to start the trader app.
To run the trader app, navigate to the application-trader directory, From here navigate to traderapp/TraderAppMain.java and run the main method.
```sh
-->

## Modules
Describe each module in the project, what their purpose is and how they are used in your program. Try to aim for at least 100 words per module.
### application-stock
The StockExchange class serves as the central server-side component in the application,
facilitating stock trading activities for traders.
It manages essential data related to both stocks and traders.
Its primary responsibilities include initiating the server and message queue.
Incoming messages from clients are first placed in the message queue, ensuring a sequential order.
These messages are subsequently dequeued and processed, guaranteeing proper execution.
The actual buying and selling operations are executed within the respective command logic.
In essence,
the StockExchange class is the core server component that coordinates
and facilitates stock trading activities with precision.



### application-trader
This module is the foundation of the trader application, comprising key components.
The central entity is the Trader class, serving as the primary client-side element.
Additionally, the module houses the TraderBotManager class, tasked with generating a roster of TraderBot objects.
This manager also takes charge of initializing and halting all the TraderBots within the list.
The TraderBot class, meanwhile, is pivotal, handling the generation of random orders dispatched to the stock exchange.
In summary, this module encapsulates the essential structures required for trader interaction,
from the client-side Trader class to the TraderBotManager's management of TraderBots,
and finally, the order-generating functionality provided by the TraderBot class.

### command
Within this module lie the fundamental commands employed by the stock exchange.
It features two pivotal classes: BuyCommand, responsible for stock acquisition, and SellCommand,
tasked with stock divestment.
Both BuyCommand and SellCommand are subclasses of the overarching Command class,
which takes on the role of command execution.
In essence, this module encapsulates the core functionalities of stock trading, with BuyCommand and SellCommand,
both extending the Command class, ensuring seamless execution of buying and selling actions.
This modular design streamlines the stock exchange's command processing,
promoting efficient and organized stock trading operations.

### message-queue
This module is home to the message queue vital for stock exchange operations.
It comprises two crucial classes: MessageQueue,
entrusted with message storage, and Message, designed for message data storage.
The MessageQueue class holds the responsibility of both message addition to the queue and removal,
ensuring seamless management of messages within the stock exchange.
In essence, this module serves as the backbone of communication,
facilitating the orderly storage and retrieval of messages essential for the stock exchange's functionality,
with MessageQueue and Message classes collaboratively maintaining this vital role.


### networking
This module houses the networking components crucial for the stock exchange.
The Server class takes the lead, initiating both the server and the message queue.
Additionally, it features the Client class, responsible for launching the client-side connection.
The Server class plays a pivotal role in receiving messages from clients
and employs a messageHandler to determine the specific handling process,
such as placing the message in the message queue.
This modular design ensures the efficient operation of the stock exchange's networking functions,
with the Server and Client classes
jointly facilitating communication and data processing between the exchange and its clients.

### order 
This module encompasses essential elements for stock exchange operations.
At its core is the Order class, serving as the parent class for all limit orders.
Two distinct subclasses, BuyOrder and SellOrder, represent different facets of limit orders.
The module also houses the Stock class, responsible for storing individual stock data.
The StockExchangeMap class functions as a comprehensive map, encompassing all stocks and traders.
It is loaded from a file during the stock exchange's initialization.
Complementing this structure is the Trader class, storing data pertaining to individual traders.
This modular design forms the foundation for organized and data-rich stock exchange functionality,
from order management to trader and stock data storage.

## Design

<!--
List all the design patterns you used in your program. For every pattern, describe the following:
- Where it is used in your application.
- What benefit it provides in your application. Try to be specific here. For example, don't just mention a pattern improves maintainability, but explain in what way it does so.
-->
Command Pattern
The command pattern is used in the stock exchange application and in the message queue.
In the stock exchange application the command pattern is used to execute the buy and sell commands.
The command pattern is used in the message queue to execute the message commands.

Observer Pattern
The observer pattern is used in the stock exchange application.
The observer pattern is used to notify the traders when a order is executed.

Factory Pattern
The factory pattern is used in the stock exchange application and in the message queue.
The factory pattern is used to create the buy and sell commands in the stock application.
The factory pattern is used to create the message commands in the message queue.

singleton pattern 
The singleton pattern is used to create the stock exchange map in the stock exchange application.

Other patterns
Throughout the program we make use of the iterator pattern to go through groups of items.


## Evaluation

<!--
Discuss the stability of your implementation. What works well? Are there any bugs? Is everything tested properly? Are there still features that have not been implemented? Also, if you had the time, what improvements would you make to your implementation? Are there things which you would have done completely differently? Try to aim for at least 250 words.
-->
Through the use of testing we are confident that our implementation is stable.
By Testing each module individually we can be sure that each module works as intended. 
We also tested the modules together to make sure that they work together as intended.
Overall we are happy with our implementation and are unaware of any bugs.

## Extras

<!--
If you implemented any extras, you can list/mention them here.
-->

___


<!-- Below you can find some sections that you would normally put in a README, but we decided to leave out (either because it is not very relevant, or because it is covered by one of the added sections) -->

<!-- ## Usage -->
<!-- Use this space to show useful examples of how a project can be used. Additional screenshots, code examples and demos work well in this space. You may also link to more resources. -->


<!-- ## Roadmap -->
<!-- Use this space to show your plans for future additions -->


<!-- ## Contributing -->
<!-- You can use this section to indicate how people can contribute to the project -->


<!-- ## License -->
<!-- You can add here whether the project is distributed under any license -->


<!-- ## Contact -->
<!-- If you want to provide some contact details, this is the place to do it -->

<!-- ## Acknowledgements  -->
