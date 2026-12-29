-- 退款/退货以负数金额记入，用于冲减支出统计；0 仍不允许
alter table expense_transaction drop constraint if exists expense_transaction_amount_check;
alter table expense_transaction add constraint expense_transaction_amount_check check (amount <> 0);
