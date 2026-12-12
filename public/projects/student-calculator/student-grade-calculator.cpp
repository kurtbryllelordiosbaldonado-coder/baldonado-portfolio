#include <iostream>
#include <iomanip>
using namespace std;


void displayMenu();
void displayGradingSystem();
string getGrade(double finalScore);
double calculateWeightedScore(double quizzes, double exams, double projects);


int main() {
    string studentName;
    double quizScore, examScore, projectScore;
    double finalScore;
    int choice;
    bool running = true;

    cout << "\n============================================\n";
    cout << "     STUDENT GRADE CALCULATOR\n";
    cout << "============================================\n";

    while (running) {
        displayMenu();


        cout << "Enter your choice: ";
        cin >> choice;

        switch (choice) {
            case 1: {  
                cin.ignore();

                cout << "\n--- Student Information ---\n";
                cout << "Enter student name: ";
                getline(cin, studentName);

                cout << "\n--- Enter Scores ---\n";
                do {
                    cout << "Quiz average (0-100): ";
                    cin >> quizScore;

                    if (quizScore < 0 || quizScore > 100) {
                        cout << "Invalid! Score must be 0-100.\n";
                    }
                } while (quizScore < 0 || quizScore > 100);

                do {
                    cout << "Exam average (0-100): ";
                    cin >> examScore;

                    if (examScore < 0 || examScore > 100) {
                        cout << "Invalid! Score must be 0-100.\n";
                    }
                } while (examScore < 0 || examScore > 100);

                do {
                    cout << "Project average (0-100): ";
                    cin >> projectScore;

                    if (projectScore < 0 || projectScore > 100) {
                        cout << "Invalid! Score must be 0-100.\n";
                    }
                } while (projectScore < 0 || projectScore > 100);

                finalScore = calculateWeightedScore(quizScore, examScore, projectScore);

                int roundedScore = (int)(finalScore + 0.5);

                if (roundedScore < 75) {
                    roundedScore = 0;  
                }

                cout << "\n============================================\n";
                cout << "           GRADE REPORT\n";
                cout << "============================================\n";
                cout << "Student Name: " << studentName << "\n";
                cout << "--------------------------------------------\n";
                cout << fixed << setprecision(2);
                cout << "Quiz Average:    " << quizScore << " (30%)\n";
                cout << "Exam Average:    " << examScore << " (40%)\n";
                cout << "Project Average: " << projectScore << " (30%)\n";
                cout << "--------------------------------------------\n";
                cout << "Final Score:     " << finalScore << "\n";
                cout << "Final Grade:     " << getGrade(roundedScore) << "\n";
                cout << "============================================\n\n";

                break;
            }

            case 2: 
                displayGradingSystem();
                break;

            case 3:
                cout << "\nThank you for using the calculator!\n\n";
                running = false;
                break;

            default:
                cout << "\nInvalid choice! Please try again.\n\n";
        }
    }

    return 0;
}


void displayMenu() {
    cout << "MENU:\n";
    cout << "1. Calculate Student Grade\n";
    cout << "2. View Grading System\n";
    cout << "3. Exit\n";
    cout << "--------------------------------------------\n";
}

void displayGradingSystem() {
    cout << "\n============================================\n";
    cout << "         GRADING SYSTEM\n";
    cout << "============================================\n";
    cout << "Weighted Computation:\n";
    cout << "  - Quizzes:  30%\n";
    cout << "  - Exams:    40%\n";
    cout << "  - Projects: 30%\n";
    cout << "--------------------------------------------\n";
    cout << "Score | Grade | Score | Grade\n";
    cout << "------+-------+-------+------\n";
    cout << " 100  |  1.0  |  87   |  2.3\n";
    cout << "  99  |  1.1  |  86   |  2.4\n";
    cout << "  98  |  1.2  |  85   |  2.5\n";
    cout << "  97  |  1.3  |  84   |  2.6\n";
    cout << "  96  |  1.4  |  83   |  2.7\n";
    cout << "  95  |  1.5  |  82   |  2.8\n";
    cout << "  94  |  1.6  |  81   |  2.9\n";
    cout << "  93  |  1.7  |  80   |  3.0\n";
    cout << "  92  |  1.8  |  79   |  3.1\n";
    cout << "  91  |  1.9  |  78   |  3.2\n";
    cout << "  90  |  2.0  |  77   |  3.3\n";
    cout << "  89  |  2.1  |  76   |  3.4\n";
    cout << "  88  |  2.2  |  75   |  3.5\n";
    cout << " <75  |  5.0  (FAILED)\n";
    cout << "============================================\n\n";
}

double calculateWeightedScore(double quizzes, double exams, double projects) {
    double weighted = (quizzes * 0.30) + (exams * 0.40) + (projects * 0.30);
    return weighted;
}

string getGrade(double score) {
    if (score == 100) return "1.0";
    else if (score == 99) return "1.1";
    else if (score == 98) return "1.2";
    else if (score == 97) return "1.3";
    else if (score == 96) return "1.4";
    else if (score == 95) return "1.5";
    else if (score == 94) return "1.6";
    else if (score == 93) return "1.7";
    else if (score == 92) return "1.8";
    else if (score == 91) return "1.9";
    else if (score == 90) return "2.0";
    else if (score == 89) return "2.1";
    else if (score == 88) return "2.2";
    else if (score == 87) return "2.3";
    else if (score == 86) return "2.4";
    else if (score == 85) return "2.5";
    else if (score == 84) return "2.6";
    else if (score == 83) return "2.7";
    else if (score == 82) return "2.8";
    else if (score == 81) return "2.9";
    else if (score == 80) return "3.0";
    else if (score == 79) return "3.1";
    else if (score == 78) return "3.2";
    else if (score == 77) return "3.3";
    else if (score == 76) return "3.4";
    else if (score == 75) return "3.5";
    else return "5.0 (FAILED)";
}

