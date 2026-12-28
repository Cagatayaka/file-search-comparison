# File Search Comparison

## Project Overview

A desktop experiment that counts the steps needed to find the same string with linear, binary and ternary search.

## Screenshots

![File Search Comparison running locally](preview.png)

## Features

- Load a pair of text files or use the supplied samples.
- Compare search positions and step counts across methods.

## Technologies Used

Java · Swing · JDK 25

## Installation

Install JDK 25 and open a terminal in the repository root. This application requires a graphical desktop. All dependencies ship with the JDK.

## How to Run Locally

```sh
javac -encoding UTF-8 -d out @sources.txt
java -cp out filesearchtool.SearchToolGUI
```

The window opened locally. Try pear, then a missing word. Keep one value per line and sort the second file lexicographically.

## Project Structure

- `src/SearchToolGUI.java` contains the search implementations and controls.
- `data.txt` and `sorted_data.txt` contain the same five words.
- `sources.txt` lists the compilation units.

## Academic Context

Algorithm exercise. The course code was not established.

## Author

Çağatay Aka · [@Cagatayaka](https://github.com/Cagatayaka)
