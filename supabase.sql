-- Supabase: run in the SQL editor. Then put your project URL + anon key in www/index.html (SUPABASE_URL / SUPABASE_KEY).
create table if not exists scores (id bigint generated always as identity primary key, name text, wins int, created_at timestamptz default now());
alter table scores enable row level security;
create policy "anyone can insert" on scores for insert with check (true);
create policy "anyone can read" on scores for select using (true);
