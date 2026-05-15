import sqlite3
import json
import os
from datetime import datetime

DB_PATH = os.path.join(
    os.path.dirname(__file__),
    "workflow.db"
)


class DatabaseManager:

    def __init__(self):

        self.conn = sqlite3.connect(
            DB_PATH,
            check_same_thread=False
        )

        self.create_tables()


    def create_tables(self):

        cursor = self.conn.cursor()

        cursor.execute(
            """
            CREATE TABLE IF NOT EXISTS workflow_logs (

                id INTEGER PRIMARY KEY AUTOINCREMENT,

                workflow_name TEXT,

                status TEXT,

                context TEXT,

                created_at TEXT
            )
            """
        )

        self.conn.commit()


    def save_workflow_log(
        self,
        workflow_name,
        status,
        context
    ):

        cursor = self.conn.cursor()

        cursor.execute(
            """
            INSERT INTO workflow_logs (

                workflow_name,
                status,
                context,
                created_at

            )
            VALUES (?, ?, ?, ?)
            """,
            (
                workflow_name,
                status,
                json.dumps(context),
                datetime.now().strftime(
                    "%Y-%m-%d %H:%M:%S"
                )
            )
        )

        self.conn.commit()


    def get_logs(self):

        cursor = self.conn.cursor()

        cursor.execute(
            """
            SELECT * FROM workflow_logs
            ORDER BY id DESC
            """
        )

        return cursor.fetchall()


    def get_total_workflows(self):

        cursor = self.conn.cursor()

        cursor.execute(
            """
            SELECT COUNT(DISTINCT workflow_name)
            FROM workflow_logs
            """
        )

        return cursor.fetchone()[0]


    def get_total_executions(self):

        cursor = self.conn.cursor()

        cursor.execute(
            """
            SELECT COUNT(*)
            FROM workflow_logs
            """
        )

        return cursor.fetchone()[0]


    def get_failed_runs(self):

        cursor = self.conn.cursor()

        cursor.execute(
            """
            SELECT COUNT(*)
            FROM workflow_logs
            WHERE status='FAILED'
            """
        )

        return cursor.fetchone()[0]


    def get_success_rate(self):

        total = self.get_total_executions()

        failed = self.get_failed_runs()

        if total == 0:
            return 100

        return round(
            ((total - failed) / total) * 100,
            2
        )