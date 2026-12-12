
class Solution {
    public int countStudents(int[] students, int[] sandwiches) {

        // Count student preferences
        int[] count = new int[2];

        for (int student : students) {
            count[student]++;
        }

        // Process sandwiches from top to bottom
        for (int sandwich : sandwiches) {

            // No student wants this sandwich
            if (count[sandwich] == 0) {
                break;
            }

            // One student takes the sandwich
            count[sandwich]--;
        }

        // Students who could not eat
        return count[0] + count[1];
    }
}
