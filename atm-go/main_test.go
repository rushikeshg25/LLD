package main

import "testing"

func TestWithdraw(t *testing.T) {
	account := Account{balance: 100}
	for _, amount := range []int64{-1, 0, 101} {
		if account.Withdraw(amount) || account.balance != 100 {
			t.Fatalf("invalid withdrawal of %d changed the account", amount)
		}
	}
	if !account.Withdraw(100) || account.balance != 0 || account.Withdraw(1) {
		t.Fatal("withdrawing the exact balance must leave an empty account")
	}
}
