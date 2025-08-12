# Stream Duplicate Resolver

## Objective
Ensure top 3 streamers in each section are unique.

## How it Works
- Takes input from `input.json`
- Ensures only first 3 unique `streamerID`s per section are retained
- Outputs to `output.json`

## Files
- input.json: Original streamers data
- output.json: Processed data with unique top 3
- StreamDuplicateResolver.java: Java program to process the JSON
