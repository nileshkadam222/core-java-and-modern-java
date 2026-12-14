
private void task(){
    System.out.println("Start task : " + Thread.currentThread());
}
void main(){
    Thread platformThread = Thread.ofPlatform().unstarted(this::task);
    platformThread.start();
}
