rem just.bat

set ver=11
set oldver=10
set Package=screws
set qpackage=com\mindprod\%package%
set title="Screwdrivers and Screws"

set jarname=C:\%qpackage%\%package%.jar
set zipname=E:\mindprod\zips\java\%package%%ver%.zip

rem kill old version
del /E  E:\mindprod\zips\java\%package%%oldver%.zip

C:
cd \%qpackage%
javac *.java

cdescribe %package%.use "Precis of %package%"
copy %package%.use E:\mindprod\zips\java\%package%.txt
REM no jar.
WZZIP -u -P %zipname% C:\%qpackage%\*.class C:\%qpackage%\*.java C:\%qpackage%\*.use C:\%qpackage%\*.bat MasterDistribution.site
describe  %zipname% %TITLE%
  

REM -30-




