impl Solution {
    pub fn get_concatenation(a: Vec<i32>) -> Vec<i32> {
        let mut result = vec![0; a.len() * 2];
        for i in 0..a.len() {
            result[i] = a[i];
        }
        for i in 0..a.len() {
            result[i + a.len()] = a[i];
        }
        result
    }
}
