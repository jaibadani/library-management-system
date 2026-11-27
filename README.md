Pre-made capstone project and UML are being pushed in stages from basic to advanced.

# Library Management System

A simple Java command-line application for managing library items, members, loans, fines, reports, and reservations.

## Features

- Add books, magazines, reference books, and members
- Borrow and return items
- Apply member-specific borrowing limits and loan durations
- Calculate late fines for books and magazines
- Search the catalogue and view loan, overdue, and inventory reports
- Reserve borrowed items and automatically issue them to the next eligible member
- Print clear success and error messages for every command

## Item Rules

| Item type | Can borrow? | Fine per day |
| --- | --- | --- |
| Book | Yes | 2 |
| Magazine | Yes | 1 |
| ReferenceBook | No | - |

## Member Rules

| Member type | Item limit | Loan period |
| --- | ---: | ---: |
| Student | 3 | 14 days |
| Staff | 4 | 21 days |
| Faculty | 5 | 30 days |

## Build and Run

Compile all source files:

```bash
javac *.java
```

Run interactively:

```bash
java Main
```

Run commands from a test file:

```bash
java Main < tests/sample.txt
```

## Commands

Commands use `|` to separate fields.

| Command | Format |
| --- | --- |
| Add book | `ADD_BOOK|id|title|author` |
| Add magazine | `ADD_MAGAZINE|id|title|issue` |
| Add reference book | `ADD_REFERENCE|id|title|author` |
| Add member | `ADD_MEMBER|id|name|STUDENT` |
| Borrow item | `BORROW|memberId|itemId` |
| Return item | `RETURN|itemId` |
| Advance days | `ADVANCE|days` |
| Search titles | `SEARCH|text` |
| List member loans | `LOANS|memberId` |
| List overdue loans | `OVERDUE` |
| Show inventory | `INVENTORY` |
| Reserve borrowed item | `RESERVE|memberId|itemId` |

## Example

```text
ADD_BOOK|B1|Introduction to Algorithms|Cormen
ADD_MEMBER|S1|Ananya Rao|STUDENT
BORROW|S1|B1
ADVANCE|15
OVERDUE
RETURN|B1
```

Output:

```text
OK
OK
OK due on day 14
OK today is day 15
B1|S1|1|2
OK fine 2
```

## Tests

The included test cases can be checked with:

```bash
javac *.java
for test in tests/*.txt; do
  java Main < "$test" > /tmp/output.txt
  diff -u "${test%.txt}.expected" /tmp/output.txt
done
```
