package main

import "fmt"

func twoSum(nums []int, target int) []int {
	seen := make(map[int]int)

	for i, num := range nums {
		rest := target - num

		if j, exists := seen[rest]; exists {
			return []int{j, i}
		}

		seen[num] = i
	}

	return nil
}

func main() {
	array := []int{2, 7, 11, 15}
	result := twoSum(array, 9)

	fmt.Printf("Resultado: %v\n", result)
}
