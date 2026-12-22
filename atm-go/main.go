package main

import "fmt"

// Account stores whole cents to avoid rounding currency during withdrawals.
type Account struct {
	balance int64
}

func (a *Account) Withdraw(cents int64) bool {
	if cents <= 0 || cents > a.balance {
		return false
	}
	a.balance -= cents
	return true
}

func main() {
	account := Account{balance: 10000}
	if account.Withdraw(2500) {
		fmt.Printf("Remaining balance: %d cents\n", account.balance)
	}
}
