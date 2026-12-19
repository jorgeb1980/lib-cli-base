package cli;

import cli.annotations.Command;
import cli.annotations.Parameter;
import cli.annotations.Run;

import java.nio.file.Path;

@Command(
    command="test-dry-run",
    description="test dry run"
)
public class SampleDryRunCommand {

    @Parameter(
        description = "If set, it will just simulate the run and report what would have been the results.",
        longName = "dry-run"
    )
    private boolean dryRun = false;

    @Run
    public int someMethod(Path cwd) {
        System.out.println(cwd);
        System.out.println(dryRun);
        return 0;
    }
}
