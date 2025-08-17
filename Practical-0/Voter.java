class voter {
    int myAge;
    int votingAge;
    public void check()
    {
        if(this.myAge>=this.votingAge)
        {
            System.out.println("User can vote");
        }
        else
        {
            System.out.println("User can't vote");
        }
    }
     public static void main(String[] args)
            {
                voter v1=new voter();
                v1.myAge=19;
                v1.votingAge=18;
                v1.check();
            }
}
