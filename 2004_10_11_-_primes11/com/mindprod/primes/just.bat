rem just.bat
set ver=11
set package=primes
set qpackage=com\mindprod\%package%

C:
CD C:\%qpackage%
javac *.java
describe %package%.use "Precis of %package%"
copy %package%.use E:\mindprod\zips\java\%package%.txt

REM add with full folder names
WZZIP -uP E:\mindprod\zips\java\%package%%ver%.zip C:\%qpackage%\*.class C:\%qpackage%\*.java C:\%qpackage%\*.use C:\%qpackage%\*.bat MasterDistribution.site

describe E:\mindprod\zips\java\%package%%ver%.zip "Primes numbers"


