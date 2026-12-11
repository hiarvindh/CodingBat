import Warmup_1, Warmup_2, String_1, String_2, List_1, List_2, Logic_1, Logic_2

def welcome():
    print("\nNOTE: This program runs the main functions of all the modules.")
    print("      Please ensure that you have the required modules in the same directory.\n\n")
    print("Welcome to CodingBat Python Solutions!\n")
    
def good_bye() -> None:
    print("\n\nAnd that concludes CodingBat's Python Method Implementations!")
    print("I hope you enjoyed!")

def main():
    welcome()
    Warmup_1.main()
    Warmup_2.main()
    String_1.main()
    List_1.main()
    Logic_1.main()
    Logic_2.main()
    String_2.main()
    List_2.main()
    good_bye()

if __name__ == "__main__":
    main()