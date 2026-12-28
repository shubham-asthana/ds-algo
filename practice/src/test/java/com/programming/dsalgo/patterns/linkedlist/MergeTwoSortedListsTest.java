package com.programming.dsalgo.patterns.linkedlist;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;

import org.junit.Test;

public class MergeTwoSortedListsTest {

    @Test
    public void mergesTwoSortedLists() {
        ListNode first = new ListNode(1, new ListNode(2, new ListNode(4)));
        ListNode second = new ListNode(1, new ListNode(3, new ListNode(4)));

        ListNode merged = new MergeTwoSortedLists().mergeTwoLists(first, second);

        assertSame(first, merged);
        int[] expected = { 1, 1, 2, 3, 4, 4 };
        for (int value : expected) {
            assertEquals(value, merged.val);
            merged = merged.next;
        }
        assertNull(merged);
    }

    @Test
    public void returnsTheNonEmptyListOrNull() {
        ListNode list = new ListNode(5);
        MergeTwoSortedLists merger = new MergeTwoSortedLists();

        assertSame(list, merger.mergeTwoLists(null, list));
        assertNull(merger.mergeTwoLists(null, null));
    }
}
