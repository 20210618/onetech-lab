create sequence app_user_seq       as bigint start with 1 increment by 1;
create sequence expense_source_seq as bigint start with 1 increment by 1;
create sequence expense_tx_seq     as bigint start with 1 increment by 1;

create table app_user (
    id            bigint primary key default nextval('app_user_seq'),
    username      varchar(50)  not null unique,
    password_hash varchar(100) not null,
    nickname      varchar(50)  not null default '',
    token_version integer      not null default 0,
    created_at    timestamptz  not null default now()
);

create table expense_source (
    id          bigint primary key default nextval('expense_source_seq'),
    user_id     bigint       not null references app_user(id) on delete cascade,
    name        varchar(80)  not null,
    kind        varchar(10)  not null check (kind in ('file', 'paste', 'manual', 'demo')),
    file_name   varchar(120),
    file_path   varchar(255),
    file_size   bigint,
    imported_at timestamptz  not null default now()
);

create table expense_transaction (
    id         bigint primary key default nextval('expense_tx_seq'),
    user_id    bigint        not null references app_user(id) on delete cascade,
    source_id  bigint        references expense_source(id) on delete cascade,
    tx_date    date          not null,
    tx_time    varchar(5)    not null default '',
    merchant   varchar(60)   not null,
    note       varchar(60)   not null default '',
    category   varchar(10)   not null,
    amount     numeric(12,2) not null check (amount > 0),
    dedupe_key varchar(120)  not null default '',
    created_at timestamptz   not null default now()
);

create table user_budget (
    user_id        bigint primary key references app_user(id) on delete cascade,
    monthly_amount numeric(12,2) not null default 0 check (monthly_amount >= 0),
    updated_at     timestamptz   not null default now()
);

create table import_upload (
    id          varchar(36) primary key,
    user_id     bigint       not null references app_user(id) on delete cascade,
    kind        varchar(10)  not null default 'file',
    file_name   varchar(120) not null,
    stored_path varchar(255) not null,
    file_size   bigint       not null,
    created_at  timestamptz  not null default now()
);

create index idx_tx_user_date     on expense_transaction (user_id, tx_date desc);
create index idx_tx_user_category on expense_transaction (user_id, category);
create index idx_tx_user_source   on expense_transaction (user_id, source_id);
create index idx_tx_user_dedupe   on expense_transaction (user_id, dedupe_key);
create index idx_source_user      on expense_source (user_id);
create index idx_upload_user      on import_upload (user_id, created_at);
