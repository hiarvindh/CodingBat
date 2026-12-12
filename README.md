# CodingBat
Solutions to the problems on [CodingBat.com](https://codingbat.com), written in both Python and Java.


## Table of Contents
- [Getting Started](#getting-started)
- [Repository Layout](#repository-layout)
- [Access Files](#access-files)
- [Running Python Files](#running-the-python-solutions)
- [Running Java Files](#running-the-java-solutions)
- [Notes](#notes)


## Getting Started

Clone the repository and move into it:

```bash
git clone https://github.com/hiarvindh/CodingBat
cd CodingBat
```


## Repository layout

```
src/
├── Python/
│   ├── Main.py          # Entry point: runs the Python examples
│   ├── HelperMethods.py # Shared helpers imported by the solution files
│   ├── String_1.py      # Solutions for the String-1 category
│   └── ...
└── Java/
    └── src/
        ├── Main.java    # Entry point: runs the Java examples
        └── ...
```


## Access files

Each language has one entry-point file that you run to see the solutions in action:

- **Python:** `src/Python/Main.py`
- **Java:** `src/Java/src/Main.java`

The solution files only define functions and classes. The entry points call them and print the results, so start there rather than running the individual solution files.


## Running the Python solutions

From the repository root:

```bash
python src/Python/Main.py
```

Python 3.9 or later is required, because the solutions use `list[int]` type hints.


## Running the Java solutions

From the repository root, run the following set of commands:

```bash
cd src/Java/src
javac Main.java
java Main
```


## Notes

- Each Python solution file has a `main()` function with the CodingBat examples, so you can also run a single category directly, such as `python src/Python/String_1.py`.
- The Python solutions use `snake_case` names and the Java solutions use `camelCase`, following each language's convention.
