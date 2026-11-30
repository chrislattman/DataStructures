use std::fmt::{self, Debug, Display};

const DEFAULT_CAPACITY_STACK: usize = 10;
const MIN_ARR_LEN_THRESHOLD_STACK: usize = 100;

/// A stack data structure (LIFO).
pub struct MyStack<T> {
    array: Vec<T>,
    size: usize,
}

impl<T> Debug for MyStack<T>
where
    T: PartialEq + Copy + Display + Debug,
{
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        write!(f, "{}", self.to_string())
    }
}

impl<T: PartialEq> PartialEq for MyStack<T> {
    fn eq(&self, other: &Self) -> bool {
        if self.size != other.size {
            return false;
        }
        for i in 0..self.size {
            if other.array[i] != self.array[i] {
                return false;
            }
        }
        true
    }
}

impl<T: PartialEq + Copy> MyStack<T> {
    fn check_capacity(&mut self) {
        if self.array.capacity() == 0 {
            self.array = Vec::with_capacity(DEFAULT_CAPACITY_STACK);
        } else if self.size == self.array.capacity() {
            self.resize(self.size * 2);
        } else if self.array.capacity() > MIN_ARR_LEN_THRESHOLD_STACK
            && self.size * 2 < self.array.capacity()
        {
            self.resize(self.array.capacity() / 2);
        }
    }

    /// Moves the elements into a new internal array with the given capacity.
    ///
    /// `Vec::with_capacity` returns an *empty* Vec (len 0), so the elements
    /// are appended with `extend_from_slice` rather than written by index.
    fn resize(&mut self, new_capacity: usize) {
        let mut new_array = Vec::with_capacity(new_capacity);
        new_array.extend_from_slice(&self.array[..self.size]);
        self.array = new_array;
    }
}

impl<T: PartialEq + Copy + Display> MyStack<T> {
    /// Returns a new `MyStack` struct with a default initial capacity of 10.
    pub fn new() -> Self {
        Self {
            array: Vec::with_capacity(DEFAULT_CAPACITY_STACK),
            size: 0,
        }
    }

    /// Empties this stack of all elements.
    pub fn clear(&mut self) {
        self.array = Vec::with_capacity(DEFAULT_CAPACITY_STACK);
        self.size = 0;
    }

    /// Compares an object with this stack for equality.
    pub fn equals(&self, object: &Self) -> bool {
        object == self
    }

    /// Checks if this stack has no elements.
    pub fn is_empty(&self) -> bool {
        self.size == 0
    }

    /// Retrieves, but does not remove, the element at the top of this stack.
    pub fn peek(&self) -> Option<T> {
        if self.is_empty() {
            return None;
        }
        Some(self.array[self.size - 1])
    }

    /// Retrieves and removes the element at the top of this stack.
    pub fn pop(&mut self) -> Option<T> {
        if self.is_empty() {
            return None;
        }
        let element = self.array[self.size - 1];
        self.size -= 1;
        self.array.truncate(self.size);
        self.check_capacity();
        Some(element)
    }

    /// Inserts an element at the top of this stack.
    pub fn push(&mut self, element: T) {
        self.check_capacity();
        // The Vec's len tracks size, so append rather than index past the end.
        self.array.push(element);
        self.size += 1;
    }

    /// Returns the number of elements in this stack.
    pub fn size(&self) -> usize {
        self.size
    }

    /// Returns a string representation of this stack, e.g. "[element1, element2, element3, ..., elementN]".
    pub fn to_string(&self) -> String {
        let mut sb = String::from('[');
        let last_index = self.size as i64 - 1;
        for i in 0..self.size {
            sb.push_str(self.array[i].to_string().as_str());
            if i as i64 != last_index {
                sb.push_str(", ");
            }
        }
        sb.push(']');
        sb
    }
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn test_push_pop() {
        let mut mystack = MyStack::new();
        assert_eq!(None, mystack.pop());
        for i in 0..500 {
            mystack.push(i);
        }
        assert_eq!(500, mystack.size());
        assert_eq!(Some(499), mystack.peek());
        for i in (50..500).rev() {
            assert_eq!(Some(i), mystack.pop());
        }
        assert_eq!(50, mystack.size());
        mystack.clear();
        assert!(mystack.is_empty());
        mystack.push(7);
        assert_eq!(Some(7), mystack.peek());
    }
}
