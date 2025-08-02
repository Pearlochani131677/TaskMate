package com.sgt.test.Revision;


public class SenderService {
    Message c;
    public SenderService(Message b){
        this.c=b;
    }
    public void sendmessage(){
        c.send();
    }
}
