# Simple Search Engine

A Java-based search engine for searching through a dataset of people's names and email addresses. The project demonstrates the **Strategy Design Pattern** for implementing different search algorithms.

## Features

- **Multiple Search Strategies:**
  - **ALL**: Find records containing ALL query words
  - **ANY**: Find records containing ANY of the query words
  - **NONE**: Find records containing NONE of the query words

- **Inverted Index**: Fast O(1) lookups using HashMap-based indexing
- **Case-Insensitive Search**: All searches are case-insensitive
- **Interactive Menu**: User-friendly command-line interface

## Requirements

- Java 8 or higher
- A data file with one person record per line

## Installation

1. Clone or download this repository
2. Navigate to the project directory

## Compilation

```bash
javac search/*.java
```

## Usage

Run the program with a data file:

```bash
java search.Main --data search/p.txt
```

### Menu Options

Once the program starts, you'll see:

```
=== Menu ===
1. Find a person
2. Print all people
0. Exit
```

### Search Strategies

When you select option 1 (Find a person), you'll be prompted to choose a search strategy:

#### ALL Strategy
Finds records containing **all** the words in your query.

**Example:**
- Query: `Bob Gray`
- Matches: Only records containing both "Bob" AND "Gray"
- Sample result: `Shannan Bob stropeshah@gmail.com` (if it contains both words)

#### ANY Strategy (Default)
Finds records containing **any** of the words in your query.

**Example:**
- Query: `Bob Gray`
- Matches: Records containing "Bob" OR "Gray" or both
- Sample results:
  - `Bob Yeh bobyeah@gmail.com`
  - `Jim Gray`
  - `Carlene Bob`

#### NONE Strategy
Finds records containing **none** of the words in your query.

**Example:**
- Query: `gmail.com`
- Matches: All records WITHOUT gmail.com addresses

## Data File Format

The data file should contain one person record per line. Each line can include:
- Name only: `Kristofer Galley`
- Name and email: `Fernando Marbury fernando_marbury@gmail.com`

See `search/p.txt` for example data.

## Example Session

```
$ java search.Main --data search/p.txt

=== Menu ===
1. Find a person
2. Print all people
0. Exit
1
Select a matching strategy: ALL, ANY, NONE
ANY
Enter a name or email to search all suitable people.
Bob

Searching with strategy: ANY
Found 4 matching result(s):

Bob Yeh bobyeah@gmail.com
Shannan Bob stropeshah@gmail.com
Carlene Bob
Agripina Bob
Bob Mans

=== Menu ===
...
```

## Architecture

### Design Patterns

- **Strategy Pattern**: Different search algorithms (ALL/ANY/NONE) are implemented as separate strategy classes
- **Factory Pattern**: `SearchStrategyFactory` creates appropriate strategy instances based on user input

### Key Classes

- `Main`: Entry point and menu controller
- `MenuHolder`: Manages data, inverted index, and search operations
- `SearchStrategy`: Abstract base class for search strategies
- `AllSearchStrategy`: Implements ALL-words matching
- `AnySearchStrategy`: Implements ANY-word matching
- `NoneSearchStrategy`: Implements NONE-word matching
- `SearchStrategyFactory`: Creates strategy instances

## Technical Details

### Inverted Index

The search engine builds an inverted index on startup:
- Maps each word (lowercase) to a list of line numbers where it appears
- Enables fast O(1) word lookups
- All words are normalized to lowercase for case-insensitive searching

### Performance

- Index building: O(n × m) where n = number of records, m = average words per record
- Search time: O(k) where k = number of query words
- Space complexity: O(n × m) for the inverted index

## Error Handling

The program handles:
- Missing or invalid command-line arguments
- File not found errors
- Invalid menu selections
- Invalid numeric input
- Empty search queries

## License

This is an educational project demonstrating Java programming concepts and design patterns.
