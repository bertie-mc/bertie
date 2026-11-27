"""Apply the selected rocket and Digital Miner recipe bundle."""
import json
from pathlib import Path

def apply(module):
    module=Path(module)
    plan=json.loads((module/"texture-work/rocket_057/plan.json").read_text(encoding="utf-8"))
    for relative,value in plan.items():
        target=module/"src/main/resources"/relative
        target.parent.mkdir(parents=True,exist_ok=True)
        target.write_text(json.dumps(value,indent=2)+"\n",encoding="utf-8")
    target=module/"src/main/resources/assets/bertieprogression/lang/en_us.json"
    lang=json.loads(target.read_text(encoding="utf-8"))
    lang.update({"block.bertieprogression.mechanical_adapter.assembly":"Assembly: one controller with one Machine Core above.",
        "block.bertieprogression.mechanical_adapter.power":"Drive both rear shafts in the same direction."})
    target.write_text(json.dumps(lang,indent=2,ensure_ascii=False)+"\n",encoding="utf-8")

if __name__=="__main__":
    import sys
    apply(sys.argv[1])
