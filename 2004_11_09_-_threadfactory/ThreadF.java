class ThreadF implements ThreadFactory{
   public Thread newThread(Runnable r){
     return new Thread(r);}}
