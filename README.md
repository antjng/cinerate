<h1 align="center">
  <br>
  <i>Movie Recommendation System</i>  
</h1>


<h4 align="center">⭐ Find out what to watch next ⭐</h4>

<p align="center">
  <a href="#overview">Overview</a> •
  <a href="#how-to-use">How To Use</a> •
  <a href="#structure">Structure</a> •
  <a href="#contributors">Contributors</a> 
</p>

## Overview
An application for recommending movies based on content similarity written in Java.

This project was developed for the group project element of COMPSCI 2ME3.

## How To Use
This project was developed with version 25 of [Java](https://adoptium.net/) in mind. Thus, all commands below assume you have JDK 25, or compatible, installed and available on your `PATH`.

#### Compilation & Running
From the project root:
```bash
cd milestone2/src
javac *.java
cd ../..
java -cp milestone2/src Main
```
Then, follow the on-screen prompts to interact with the system.

#### Testing
For this milestone, we focused on **manual system testing** rather than a fully automated unit test suite.

All tests are documented in the **Testing Log** (see `milestone2/docs/`), where each test case is linked to a functional requirement (e.g., `4.1-1 – REQ-1`, `4.2-3 – REQ-3`, etc.).

##### 1. Testing Methodology

1. **Run the application**:
See the instructions for running the system.

2. **Testing Log**:
For each test case in the Testing Log:
- Use the **“Preconditions”** section to set up any required files or state.
- Follow the **Step # / Test Step Description / Test Data** instructions (e.g., “enter invalid movie ID”, “select Browse Movies”, etc.).
- Note the console output and compare it to the **Expected Result**.
- Mark the test as **Pass** or **Fail** in the log.
        
3. **File-based tests**:
Some tests require manipulating input files:
- **Missing file**: temporarily delete or rename `movies.txt` or `my_ratings.txt`.
- **Empty file**: create a file with only the header row.
- **Malformed lines**: add rows with missing fields, invalid numbers, or invalid dates.

4. **Test location**:
As testing is manual, the “location” of the tests is:
- The **Testing Log document**, which defines each test case, and
- The main program (`UserInterface`) plus the data files in `milestone2/data/` that are modified for each scenario. Some of these cases use specially created versions of the data files which can be found in `milestone2/tempfiles`.

There are some `*Test.java` files (e.g., `MoviesReaderTest`, `MyRatingsReaderTest`) which were used during development as simple drivers, but the primary source of truth for marking is the Testing Log + manual execution of the program.

### Limitations and Bugs
- **Unit test files are not fully connected.**  
There are some `*Test.java` files (e.g., `MoviesReaderTest.java`, `MyRatingsReaderTest.java`, `RatingManagerTest.java`, `RecommendationEngineTest.java`, `UserInterfaceTest.java`), but they are not part of a complete automated testing and may not compile or run on all machines without adjustment. Our testing for this milestone is primarily **manual** and documented in the Testing Log.
    
- **Recommendation algorithm details.**  
The final implementation of the recommendation logic does not exactly match the original requirement "identify all movies rated 4 or higher and build  
recommendations purely from those." Instead, we use a genre-based profile and popularity score as documented in the SDD and Testing Log. This is noted in the test case for `4.3-1`, which is marked as “not implemented as originally specified.”

## Structure
### Directory Layout
```bash
.
├── .github
│   ├── .keep
├── lib
│   └── junit-platform-console-standalone-1.13.0-M3.jar
├── milestone1
│   ├── data
│   │   ├── movies.txt
│   │   └── my_ratings.txt
│   ├── docs
│   │   ├── SDD.pdf
│   │   └── SRS.pdf
│   └── src
│       ├── Catalogue.java
│       ├── Genre.java
│       ├── Movie.java
│       ├── MoviesReader.java
│       ├── MyRatingsReader.java
│       ├── PopularityRanker.java
│       ├── RatingManager.java
│       ├── RecommendationEngine.java
│       ├── UserInterface.java
│       └── UserRating.java
├── milestone2
│   ├── data
│   │   ├── movies.txt
│   │   └── my_ratings.txt
│   ├── docs
│   │   ├── Final Product Backlog - PBI.pdf
│   │   ├── Final Product Backlog.xlsx
│   │   ├── Final Sprint Backlog - Sheet1.pdf
│   │   ├── Final Sprint Backlog.xlsx
│   │   ├── Initial Product Backlog - PBI.pdf
│   │   ├── Initial Product Backlog.xlsx
│   │   ├── Initial Sprint Backlog - Sheet1.pdf
│   │   └── Initial Sprint Backlog.xlsx
│   ├── src
│   │   ├── Catalogue.java
│   │   ├── Genre.java
│   │   ├── Main.java
│   │   ├── Movie.java
│   │   ├── MoviesReader.java
│   │   ├── MyRatingsReader.java
│   │   ├── RatingManager.java
│   │   ├── RecommendationEngine.java
│   │   ├── UserInterface.java
│   │   └── UserRating.java
│   └── testing
│       ├── MoviesReaderTest.java
│       ├── MyRatingsReaderTest.java
│       ├── RatingManagerTest.java
│       ├── RecommendationEngineTest.java
│       ├── testing_log.pdf
│       └── UserInterfaceTest.java
└── README.md
```
### Data File Structure
The system uses two CSV files:

#### `movies.txt`
**Purpose:** master catalogue of all movies that can be recommended or rated.
**Location:** `milestone1/data/movies.txt` (and similarly for milestone2).
**Encoding:** UTF-8
**Header row:**
```
movie_id,title,director,year,genres,avg_rating,num_ratings
```
**Columns:**
|Column|Type|Description|
|---|---|---|
|`movie_id`|int|Unique positive ID for the movie.|
|`title`|String|Movie title. No commas are expected inside the title.|
|`director`|String|Director’s name. No commas are expected inside the name.|
|`year`|int|Year the movie was released.|
|`genres`|String|One or more genres separated by `;` (e.g., `Action;Drama;Sci-Fi`).|
|`avg_rating`|double|Average rating from 0.0 to 5.0 (inclusive), one decimal place.|
|`num_ratings`|int|Number of ratings that contributed to `avg_rating` (non-negative integer).|

Example:
```
movie_id,title,director,year,genres,avg_rating,num_ratings
16,The Lord of the Rings: The Two Towers,Peter Jackson,2002,Adventure;Drama;Fantasy,4.6,2098
17,Interstellar,Christopher Nolan,2014,Adventure;Drama;Sci-Fi,4.5,2987
```

#### `my_ratings.txt`
**Purpose:** stores the current user’s personal ratings.
**Location:** `milestone1/data/my_ratings.txt` (and similarly for milestone2).
**Header row:**
```
movie_id,rating,timestamp
```
**Columns:**
|Column|Type|Description|
|---|---|---|
|`movie_id`|int|ID of a movie present in `movies.txt`.|
|`rating`|double|User rating from 0.0 to 5.0 (inclusive), stored with one decimal.|
|`timestamp`|date|Date the rating was created/updated, in `YYYY-MM-DD` format.|

Example:
```
movie_id,rating,timestamp
3,5,2024-10-15
6,5,2024-10-18
```

## Contributors
- Tala Idris
- Irene Chen
- Anita Jiang
- Kanza Alam