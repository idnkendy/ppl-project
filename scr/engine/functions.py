from scr.database.db import (
    DatabaseManager
)

db = DatabaseManager()


def approve():

    print(
        "[APPROVE] Approved"
    )


def reject():

    print(
        "[REJECT] Rejected"
    )


def review():

    print(
        "[REVIEW] Needs review"
    )


def send_email():

    print(
        "[EMAIL] Sent email"
    )


def notify_student():

    print(
        "[NOTIFY] Student notified"
    )


def save_database(
    workflow_name=None,
    context=None
):

    db.save_workflow_log(
        workflow_name,
        "SUCCESS",
        context
    )


FUNCTION_REGISTRY = {

    "approve": approve,

    "review": review,

    "reject": reject,

    "sendEmail": send_email,

    "saveDatabase": save_database,

    "notifyStudent": notify_student
}