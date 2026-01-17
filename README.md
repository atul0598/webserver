Web Server Project (Single-threaded & Multi-threaded)- 
This project demonstrates the implementation of a basic web server in Java with both single-threaded and multi-threaded approaches. It is designed to showcase core concepts of network programming, threading, and concurrency.

Project Overview

The repository contains two implementations:

SingleThreaded Web Server- 

Handles one client request at a time,

Simple and easy to understand,

Demonstrates the limitations of single-threaded servers.

MultiThreaded Web Server- 

Handles multiple client requests concurrently,

Uses threads to improve performance and responsiveness,

Demonstrates real-world server design principles,

Tech Stack-

Java

Java Sockets (ServerSocket, Socket)

Multithreading (Thread / Runnable)

How It Works-

Single-threaded Server-

Server listens on a port

Accepts one client connection

Processes request fully before accepting the next

Multi-threaded Server-

Server listens on a port

For each client request:

Creates a new thread

Handles multiple clients in parallel

How to Run

Compile the Java files

Run the server class

Send requests using browser or tools like curl
