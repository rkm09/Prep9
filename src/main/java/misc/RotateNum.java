package misc;

import java.util.List;

public class RotateNum {
    static void main() {
        List<Integer> nums = List.of(2,3,4);
    }


}

/*
Given a permutation arr of length n over [1, n], the ordering constraint: cyclic left shifts (Operation i) are
forbidden after any swap (Operation ii) — partitions every valid operation sequence into two phases:
i) Apply r cyclic left shifts (0 <= r < n), producing the rotated array B_r where B_r[i] = {arr}[(i + r) mod n].
ii) Apply swap s once to transform B_r into [1, 2,..., n].
Example:
arr = {2,3,1}
ans: 2 ops. Shift left twice;

Example:
arr = {3,2,1}
ans: 1 (swap 1 and 3).
 */

/*
List<String> arr. A sequence [1..n] which is rotated.
Two ops allowed to get it sorted back to the original list.[1..n]
i) Shift from the left [3,2,1] rotated once becomes [2,1,3] -- op any number of time
ii) Swap once any element with any other -- no op can be performed after this.
Return min ops needed to get it to original sorted list of 1..n
 */
