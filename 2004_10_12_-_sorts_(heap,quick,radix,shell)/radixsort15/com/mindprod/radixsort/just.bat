REM Just.bat just copy crucial files to E:\mindprod
set ver=15
set oldver=14
set package=radixsort
set qpackage=com\mindprod\%package%
C:
CD  C:\%qpackage%
javac *.java

describe %package%.use "Precis of %package%"
copy %package%.use E:\mindprod\zips\java\%package%.txt

REM add with full folder names
WZZIP -uP E:\mindprod\zips\java\%package%%ver%.zip C:\%qpackage%\*.class C:\%qpackage%\*.java C:\%qpackage%\*.use C:\%qpackage%\*.bat MasterDistribution.site
describe E:\mindprod\zips\java\%package%%ver%.zip "RadixSort"

del /E  E:\mindprod\zips\java\%package%%oldver%.zip
REM -30-


