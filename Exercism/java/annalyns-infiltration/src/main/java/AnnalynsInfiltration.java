class AnnalynsInfiltration {
    public static boolean canFastAttack(boolean knightIsAwake) {
        if(knightIsAwake==true){
            return false;
        }else{
            return true;
        }
    }

    public static boolean canSpy(boolean knightIsAwake, boolean archerIsAwake, boolean prisonerIsAwake) {
    
    return knightIsAwake||archerIsAwake||prisonerIsAwake;
    }

    public static boolean canSignalPrisoner(boolean archerIsAwake, boolean prisonerIsAwake) {
    return prisonerIsAwake && !archerIsAwake;
    }

    public static boolean canFreePrisoner(boolean knightIsAwake, boolean archerIsAwake, boolean prisonerIsAwake, boolean petDogIsPresent) {
       if(petDogIsPresent &&!archerIsAwake){
       return true;

       }else if(!petDogIsPresent && !knightIsAwake && !archerIsAwake && prisonerIsAwake){
        return true;

       }else{
        return false;
       }
    }
}
