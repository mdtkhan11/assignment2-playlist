# Playlist — Java OOP Assignment 2
## 1. Overview and class diagram

This program models the core of a music playlist application. An Artist stores immutable information about a musician. A Song belongs to one artist and tracks plays and likes. A Playlist stores songs in order and can share a song with other playlists. The classes validate input and keep their fields private.

[class diagram](docs/classes.png)

## 2. Build and run

Requirements: Java 17 or newer.

From the project root, run:

powershell
javac -d out src/*.java
java -cp out Main
java -cp out LabTests

or click Ctrl+F5 buttons

### Main output

![Main](docs/screenshots/main.png)

### Test output

![Tests](docs/screenshots/tests.png)

## 3. Design and debugging

getArtist() can return the artist object because its fields are final and it has no setters. The caller cannot change the artist through its public API.
getSongs() returns a new array so that changing the array cannot change the playlist's internal order or contents. The array still contains references to the same song objects.
The link between Playlist and Song is aggregation because a song can exist independently of a playlist and can belong to several playlists at once.

"Bug and fix:" I encountered a bug in the remove() method when deleting a song from the playlist. After shifting the remaining songs to the left, I was clearing the wrong array position. This caused an incorrect element to remain in the array. I found the bug by testing the method with different indexes. I fixed it by setting the last occupied position to null using songs[count - 1] = null after shifting the elements.

## 4. AI use

Claude was used to understand how the assigment works,to understand what topics of OOP is in the assignment  Also, Claude helped to check my code,to detect my mistakes in coding. Moreover, ChatGPT helped with the diagram,by providing a prompt for PlantUML.
