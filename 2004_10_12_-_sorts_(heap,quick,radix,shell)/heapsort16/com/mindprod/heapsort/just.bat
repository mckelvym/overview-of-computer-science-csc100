REM Just.bat just copy crucial files to E:\mindprod

set ver=16
set oldver=15
set package=heapsort
set qpackage=com\mindprod\%package%

del /E  E:\mindprod\zips\java\%package%%oldver%.zip

C:
CD C:\%qpackage%
javac *.java
describe %package%.use "Precis of %package%"

copy %package%.use E:\mindprod\zips\java\%package%.txt

REM add with full folder names
WZZIP -uP E:\mindprod\zips\java\%package%%ver%.zip C:\%qpackage%\*.class C:\%qpackage%\*.java C:\%qpackage%\*.use C:\%qpackage%\*.bat  MasterDistribution.site
describe E:\mindprod\zips\java\%package%%ver%.zip "HeapSort"
del /E  E:\mindprod\zips\java\%package%%oldver%.zip
REM -30-


