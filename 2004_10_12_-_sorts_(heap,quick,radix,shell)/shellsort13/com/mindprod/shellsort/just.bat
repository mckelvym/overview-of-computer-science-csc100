REM Just.bat just copy crucial files to E:\mindprod
set ver=13
set oldver=12
set package=shellsort
set qpackage=com\mindprod\%package%
C:
CD C:\%qpackage%
javac *.java
describe %package%.use "Precis of %package%"

copy %package%.use E:\mindprod\zips\java\%package%.txt

REM add with full folder names
WZZIP -uP E:\mindprod\zips\java\%package%%Ver%.zip C:\%qpackage%\*.class C:\%qpackage%\*.java C:\%qpackage%\*.use C:\%qpackage%\*.bat MasterDistribution.site

describe E:\mindprod\zips\java\%package%%Ver%.zip "%package%"
del /E  E:\mindprod\zips\java\%package%%oldVer%.zip
REM -30-


